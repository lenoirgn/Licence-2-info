<?php 

function makeListe(array $elems){
    $res="<ul> ";
    foreach($elems as $el){
        $res.="<li>".$el."</li>";
    }
    return $res."</ul>";
}

function makeHtml(){

}
?>