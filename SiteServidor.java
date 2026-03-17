import java.io.*;
import java.net.*;

public class SiteServidor {

    public static void main(String[] args) throws Exception {

        ServerSocket servidor = new ServerSocket(8080);
        System.out.println("Servidor rodando em http://localhost:8080");

        while (true) {
            Socket cliente = servidor.accept();

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(cliente.getInputStream(), "UTF-8"));
            OutputStream saida = cliente.getOutputStream();

            String linha;
            while ((linha = entrada.readLine()) != null && !linha.isEmpty()) {
                System.out.println(linha);
            }

            String html = """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>DS Prestadora de Serviços</title>
                    <style>
                        * {
                            margin: 0;
                            padding: 0;
                            box-sizing: border-box;
                        }

                        body {
                            font-family: Arial, sans-serif;
                            background-color: #f5f7fa;
                            color: #333;
                            line-height: 1.6;
                        }

                        header {
                            background: linear-gradient(135deg, #0f172a, #1d4ed8);
                            color: white;
                            padding: 25px 40px;
                            display: flex;
                            justify-content: space-between;
                            align-items: center;
                            flex-wrap: wrap;
                        }

                        header h1 {
                            font-size: 28px;
                        }

                        header p {
                            font-size: 14px;
                            margin-top: 5px;
                            color: #dbeafe;
                        }

                        nav a {
                            color: white;
                            text-decoration: none;
                            margin-left: 20px;
                            font-weight: bold;
                            transition: 0.3s;
                        }

                        nav a:hover {
                            color: #93c5fd;
                        }

                        .hero {
                            background: linear-gradient(rgba(15,23,42,0.75), rgba(29,78,216,0.65)),
                                        url('https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&w=1400&q=80');
                            background-size: cover;
                            background-position: center;
                            color: white;
                            text-align: center;
                            padding: 100px 20px;
                        }

                        .hero h2 {
                            font-size: 42px;
                            margin-bottom: 20px;
                        }

                        .hero p {
                            font-size: 18px;
                            max-width: 700px;
                            margin: 0 auto 25px;
                        }

                        .btn {
                            display: inline-block;
                            background-color: #25D366;
                            color: white;
                            padding: 14px 24px;
                            text-decoration: none;
                            border-radius: 8px;
                            font-weight: bold;
                            transition: 0.3s;
                        }

                        .btn:hover {
                            background-color: #1ebe5d;
                            transform: scale(1.05);
                        }

                        .container {
                            max-width: 1100px;
                            margin: auto;
                            padding: 60px 20px;
                        }

                        .section-title {
                            text-align: center;
                            font-size: 32px;
                            color: #0f172a;
                            margin-bottom: 20px;
                        }

                        .section-subtitle {
                            text-align: center;
                            color: #555;
                            margin-bottom: 40px;
                        }

                        .sobre {
                            background-color: white;
                            padding: 30px;
                            border-radius: 14px;
                            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
                            margin-bottom: 50px;
                        }

                        .cards {
                            display: grid;
                            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
                            gap: 20px;
                        }

                        .card {
                            background-color: white;
                            border-radius: 14px;
                            padding: 25px;
                            box-shadow: 0 4px 15px rgba(0,0,0,0.08);
                            transition: 0.3s;
                        }

                        .card:hover {
                            transform: translateY(-5px);
                        }

                        .card h3 {
                            color: #1d4ed8;
                            margin-bottom: 12px;
                        }

                        .contato {
                            margin-top: 50px;
                            background: linear-gradient(135deg, #1e293b, #2563eb);
                            color: white;
                            padding: 35px;
                            border-radius: 14px;
                            box-shadow: 0 4px 15px rgba(0,0,0,0.12);
                        }

                        .contato p {
                            margin: 10px 0;
                            font-size: 17px;
                        }

                        .contato .btn {
                            margin-top: 20px;
                            background-color: #25D366;
                        }

                        footer {
                            background-color: #0f172a;
                            color: white;
                            text-align: center;
                            padding: 20px;
                            margin-top: 50px;
                        }

                        @media (max-width: 768px) {
                            header {
                                flex-direction: column;
                                text-align: center;
                            }

                            nav {
                                margin-top: 15px;
                            }

                            nav a {
                                display: inline-block;
                                margin: 8px 10px;
                            }

                            .hero h2 {
                                font-size: 30px;
                            }

                            .hero p {
                                font-size: 16px;
                            }
                        }
                    </style>
                </head>
                <body>

                    <header>
                        <div>
                            <h1>DS Prestadora de Serviços</h1>
                            <p>Qualidade, confiança e compromisso em cada serviço</p>
                        </div>
                        <nav>
                            <a href="#inicio">Início</a>
                            <a href="#sobre">Sobre</a>
                            <a href="#servicos">Serviços</a>
                            <a href="#contato">Contato</a>
                        </nav>
                    </header>

                    <section class="hero" id="inicio">
                        <h2>Soluções profissionais para atender você</h2>
                        <p>
                            A DS Prestadora de Serviços oferece atendimento com responsabilidade,
                            dedicação e foco na satisfação do cliente.
                        </p>
                        <a class="btn" href="https://wa.me/5566997192295" target="_blank">Solicitar orçamento</a>
                    </section>

                    <div class="container">
                        <section id="sobre">
                            <h2 class="section-title">Sobre a Empresa</h2>
                            <p class="section-subtitle">Conheça um pouco mais sobre nosso trabalho</p>

                            <div class="sobre">
                                <p>
                                    A DS Prestadora de Serviços atua com seriedade, eficiência e profissionalismo.
                                    Nosso objetivo é entregar serviços de qualidade, buscando sempre atender
                                    nossos clientes da melhor forma possível.
                                </p>
                                <br>
                                <p>
                                    Trabalhamos com dedicação, organização e compromisso, oferecendo soluções
                                    práticas para diferentes necessidades.
                                </p>
                            </div>
                        </section>

                        <section id="servicos">
                            <h2 class="section-title">Nossos Serviços</h2>
                            <p class="section-subtitle">Veja algumas áreas em que podemos atender você</p>

                            <div class="cards">
                                <div class="card">
                                    <h3>Serviços Gerais</h3>
                                    <p>Atendimento prático e eficiente para diferentes tipos de demandas.</p>
                                </div>

                                <div class="card">
                                    <h3>Manutenção</h3>
                                    <p>Suporte em atividades de manutenção com responsabilidade e cuidado.</p>
                                </div>

                                <div class="card">
                                    <h3>Limpeza e Organização</h3>
                                    <p>Serviços com foco em qualidade, capricho e bom atendimento.</p>
                                </div>

                                <div class="card">
                                    <h3>Atendimento Empresarial</h3>
                                    <p>Apoio para empresas que precisam de agilidade e confiança nos serviços.</p>
                                </div>
                            </div>
                        </section>

                        <section class="contato" id="contato">
                            <h2>Entre em Contato</h2>
                            <p><strong>Telefone:</strong> (66) 99719-2295</p>
                            <p><strong>Email:</strong> contato@dsservicos.com</p>
                            <p><strong>Localização:</strong> Brasil</p>
                            <a class="btn" href="https://wa.me/5566997192295" target="_blank">Falar no WhatsApp</a>
                        </section>
                    </div>

                    <footer>
                        <p>© 2026 DS Prestadora de Serviços - Todos os direitos reservados.</p>
                    </footer>

                </body>
                </html>
                """;

            String resposta =
                    "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/html; charset=UTF-8\r\n\r\n" +
                    html;

            saida.write(resposta.getBytes("UTF-8"));
            saida.flush();

            saida.close();
            cliente.close();
        }
    }
}