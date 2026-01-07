# Docs para VidaQuest

Archivos incluidos:
- `ER_diagram.puml` — Diagrama ER en PlantUML con entidades principales.
- `mockups/home.svg` — Mockup de la pantalla principal (Dashboard).
- `mockups/avatar.svg` — Mockup de la pantalla de personalización del avatar.

Cómo ver el diagrama PlantUML:
- Usar un servidor PlantUML online: `https://www.plantuml.com/plantuml` añadiendo el código.
- O localmente con `plantuml` (requiere Java):

```bash
# instalar plantuml (ej. en Ubuntu)
sudo apt install plantuml
# renderizar PNG
plantuml docs/ER_diagram.puml
```

Cómo ver los SVG: abrir en un navegador o visor de imágenes.

Notas:
- Los mockups son wireframes iniciales; diseñador puede convertir a prototipo Figma.
- El diagrama es simplificado para la fase de arquitectura; ajustar según cambios de modelo.
