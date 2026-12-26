<?php
$nom="sow";
$prenom="Mamadou";
$age = 23;
$note=14;
echo "Bonjour! ".$nom." ".$prenom."<br>";
if ($age >= 18) {
    echo "Tu es majeur. <br>";
} else {
    echo "Tu es mineur. <br>";
}

$note = 15;
// conditionel
if ($note >= 16) {
    echo "Très bien";
} elseif ($note >= 14) {
    echo "Bien";
} elseif ($note >= 10) {
    echo "Passable";
} else {
    echo "Ajourné";
}
echo "<br>";
//boucle

for ($i = 1; $i <= 5; $i++) {
    echo $i . "<br>";
}
 
?>