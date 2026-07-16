package webapp;

import Datos.ClienteDaoJDBC;
import Dominio.Cliente;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/ServletControlador")
public class ServletControlador extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion != null) {
            switch (accion) {
                case "editar":
                    this.editarCliente(request, response);
                    break;

                case "eliminar":
                    String codClienteStr = request.getParameter("cod_cliente");

                    if (codClienteStr == null || codClienteStr.trim().isEmpty()) {
                        System.out.println("Error: ID cliente no proporcionado.");
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID cliente inválido.");
                        break;
                    }

                    try {
                        int codCliente = Integer.parseInt(codClienteStr.trim());
                        this.eliminarCliente(request, response, codCliente);
                    } catch (NumberFormatException e) {
                        System.out.println("Error formato ID cliente: " + e.getMessage());
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato inválido.");
                    }
                    break;

                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void accionDefault(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> clientes = new ClienteDaoJDBC().listar();
        System.out.println("clientes = " + clientes);

        HttpSession sesion = request.getSession();
        sesion.setAttribute("clientes", clientes);
        sesion.setAttribute("totalClientes", clientes.size());

        response.sendRedirect("Cliente.jsp");
    }

    private void editarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int codCliente = Integer.parseInt(request.getParameter("cod_cliente"));

        Cliente cliente = new ClienteDaoJDBC().encontrar(new Cliente(codCliente));

        request.setAttribute("cliente", cliente);

        String jspEditar = "/WEB-INF/paginas/Cliente/editarCliente.jsp";
        request.getRequestDispatcher(jspEditar).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion != null) {
            switch (accion) {
                case "insertar":
                    this.insertarCliente(request, response);
                    break;

                case "modificar":
                    this.modificarCliente(request, response);
                    break;

                case "buscar":
                    this.buscarCliente(request, response);
                    break;

                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }


    private void insertarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre_razon_social");
        long nit = Long.parseLong(request.getParameter("identificacion_nit"));
        String correo = request.getParameter("correo");
        long telefono = Long.parseLong(request.getParameter("telefono"));
        String contacto = request.getParameter("contacto");
        String direccion = request.getParameter("direccion");


        Cliente cliente = new Cliente(nombre, nit, correo, telefono, contacto, direccion);

        int registrosModificados = new ClienteDaoJDBC().insertar(cliente);
        System.out.println("registrosModificados = " + registrosModificados);

        this.accionDefault(request, response);
    }

    private void modificarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int codCliente = Integer.parseInt(request.getParameter("cod_cliente"));

        if (codCliente == 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID inválido");
            return;
        }

        String nombre = request.getParameter("nombre_razon_social");
        String correo = request.getParameter("correo");
        String contacto = request.getParameter("contacto");
        String direccion = request.getParameter("direccion");

        long nit = Long.parseLong(request.getParameter("identificacion_nit"));
        long telefono = Long.parseLong(request.getParameter("telefono"));

        if (nombre == null || nombre.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Campos obligatorios.");
            return;
        }

        Cliente cliente = new Cliente(
                codCliente,
                nombre.trim(),
                nit,
                correo.trim(),
                telefono,
                contacto.trim(),
                direccion.trim()
        );

        int registrosModificados = 0;

        try {
            registrosModificados = new ClienteDaoJDBC().actualizar(cliente);
            System.out.println("Registros modificados = " + registrosModificados);
        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }

        this.accionDefault(request, response);
    }

    private void eliminarCliente(HttpServletRequest request, HttpServletResponse response, int codCliente2)
            throws ServletException, IOException {

        int codCliente = Integer.parseInt(request.getParameter("cod_cliente"));

        Cliente cliente = new Cliente(codCliente);

        int registrosModificados = new ClienteDaoJDBC().eliminar(cliente);
        System.out.println("registrosModificados = " + registrosModificados);

        this.accionDefault(request, response);
    }
    private void buscarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String textoBusqueda = request.getParameter("textoBusqueda");

        List<Cliente> clientes = new ClienteDaoJDBC().buscar(textoBusqueda);

        HttpSession sesion = request.getSession();
        sesion.setAttribute("clientes", clientes);
        sesion.setAttribute("totalClientes", clientes.size());

        response.sendRedirect("Cliente.jsp");
    }






}