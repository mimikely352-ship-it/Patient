<?php
if (isset($_GET['id'])) {
    $id = (int) $_GET['id'];
} else {
    $id = 0;
}

$json = @file_get_contents("http://localhost:8080/extra2/api/patients");
if ($json !== false) {
    $patients = json_decode($json, true);
} else {
    $patients = [];
}

if (!is_array($patients)) {
    $patients = [];
}

$patient = null;

foreach ($patients as $p) {
    if (isset($p['idPatient'])) {
        $idCourant = $p['idPatient'];
    } else {
        $idCourant = 0;
    }

    if ($idCourant == $id) {
        $patient = $p;
        break;
    }
}?>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Fiche Patient</title>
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
            max-width: 540px;
            margin: 50px auto;
            padding: 36px 38px;
            background: #ffffff;
            border-radius: 28px;
            border: 1px solid #e6efe9;
            box-shadow: 0 20px 50px rgba(15, 77, 60, 0.10);
        }
        h1 {
            margin: 0 0 28px;
            text-align: center;
            color: #0d2b22;
            font-size: 28px;
            font-weight: 700;
            letter-spacing: -0.5px;
        }
        h1::before {
            content: "";
            display: block;
            width: 42px;
            height: 42px;
            margin: 0 auto 14px;
            background: linear-gradient(135deg, #3aa876, #0f4d3c);
            border-radius: 0 100% 0 100%;
        }
        p {
            margin: 0 0 12px;
            padding: 14px 18px;
            background: #f3f8f4;
            border: 1px solid #e1eee6;
            border-radius: 14px;
            font-size: 15px;
            color: #0d2b22;
        }
        p strong {
            display: inline-block;
            min-width: 150px;
            color: #0f4d3c;
            font-weight: 600;
        }
        @media (max-width: 560px) {
            body {
                margin: 0;
                border-radius: 0;
                border: none;
                padding: 28px 20px;
            }
            p strong {
                display: block;
                min-width: 0;
                margin-bottom: 2px;
            }
        }
    </style>
</head>
<body>
    <h1>Fiche Patient</h1>
    <?php if ($patient): ?>
        <!-- <p><strong>ID :</strong> <?= ((string) ($patient['idPatient'])) ?></p> -->
        <p><strong>Nom :</strong> <?= ((string) ($patient['nom'])) ?></p>
        <p><strong>Prénom :</strong> <?= ((string) ($patient['prenom'])) ?></p>
        <p><strong>Date de naissance :</strong> <?= ((string) ($patient['dateNaissance'])) ?></p>
        <p><strong>Email :</strong> <?= ((string) ($patient['email'])) ?></p>
    <?php else: ?>
        <p>Aucune information trouvée pour ce patient.</p>
    <?php endif; ?>
</body>
</html>