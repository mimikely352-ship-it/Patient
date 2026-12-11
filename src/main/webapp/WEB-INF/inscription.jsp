<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <style>
        html {
            min-height: 100%;
            background:
                radial-gradient(circle at 15% 10%, #e3f1e7 0, transparent 45%),
                radial-gradient(circle at 90% 90%, #e8f3ec 0, transparent 40%),
                #faf9f5;
        }
        body {
            font-family: "Inter", "Segoe UI", Roboto, Arial, sans-serif;
            color: #0d2b22;
            max-width: 430px;
            margin: 50px auto;
            padding: 36px 38px;
            background: #ffffff;
            border-radius: 28px;
            border: 1px solid #e6efe9;
            box-shadow: 0 20px 50px rgba(15, 77, 60, 0.10);
        }
        h2 {
            margin: 0 0 28px;
            text-align: center;
            color: #0d2b22;
            font-size: 28px;
            font-weight: 700;
            letter-spacing: -0.5px;
        }
        h2::before {
            content: "";
            display: block;
            width: 42px;
            height: 42px;
            margin: 0 auto 14px;
            background: linear-gradient(135deg, #3aa876, #0f4d3c);
            border-radius: 0 100% 0 100%;
        }
        body > div {
            margin-bottom: 18px;
            padding: 11px 14px;
            background: #fdf0ee;
            border: 1px solid #f5cfc9;
            border-radius: 12px;
            font-size: 14px;
        }
        form br {
            display: none;
        }
        label {
            display: block;
            margin-bottom: 6px;
            font-size: 13px;
            font-weight: 600;
            color: #0f4d3c;
        }
        input {
            width: 100%;
            box-sizing: border-box;
            margin-bottom: 18px;
            padding: 12px 16px;
            font-size: 15px;
            color: #0d2b22;
            background: #f3f8f4;
            border: 1px solid #dcebe2;
            border-radius: 12px;
            transition: border-color 0.2s, box-shadow 0.2s, background 0.2s;
        }
        input:focus {
            outline: none;
            background: #ffffff;
            border-color: #0f4d3c;
            box-shadow: 0 0 0 4px rgba(15, 77, 60, 0.12);
        }
        button {
            width: 100%;
            padding: 14px;
            margin-top: 6px;
            font-size: 15px;
            font-weight: 600;
            color: #ffffff;
            background: #0f4d3c;
            border: none;
            border-radius: 999px;
            cursor: pointer;
            transition: background 0.2s, transform 0.15s, box-shadow 0.15s;
        }
        button::after {
            content: "→";
            margin-left: 10px;
        }
        button:hover {
            background: #0a3a2d;
            transform: translateY(-1px);
            box-shadow: 0 8px 18px rgba(15, 77, 60, 0.28);
        }
        button:active {
            transform: translateY(0);
        }
        @media (max-width: 480px) {
            body {
                margin: 0;
                border-radius: 0;
                border: none;
                padding: 28px 20px;
            }
        }
    </style>
</head>
<body>
    <h2>S'inscrire</h2>
    <% if (request.getAttribute("erreur") != null) { %>
    <div style="color: red;"><%= request.getAttribute("erreur") %></div>
<% } %>
    <form action="savePatient" method="POST">
        <label>Nom :</label>
        <input type="text" name="p.nom" ><br><br>

        <label>Prenom :</label>
        <input type="text" name="p.prenom" ><br><br>

        <label>Date de naissance :</label>
        <input type="date" name="p.dateNaissance" ><br><br>

        <label>Email:</label>
        <input type="email" name="p.email" ><br><br>

        <label>Mot de passe:</label>
        <input type="password" name="p.motDePasse"><br><br>

        <button type="submit">Envoyer</button>
    </form>

</body>
</html>