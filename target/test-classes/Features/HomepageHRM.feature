Feature: Homepage Orange HRM

Scenario Outline: Accerder aux pages de chaque meu homepage

Given utilisateur est connecte avec le bon username "Admin" et le bon password "admin123"

When utilisateur clique sur le menu "<menu>"

Then la page de menu est affiche "<menu>"

Examples:
|menu       |
|Admin      |
|PIM        |
|Leave      |
|Time       |
|Recruitment|
|My Info    |
|Performance|
|Dashboard  |
|Directory  |
|Maintenance|
|Claim      |
|Buzz       |