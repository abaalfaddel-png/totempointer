{
  "schemaVersion": 1,
  "id": "totempointer",
  "version": "${version}",
  "name": "Totem Pointer",
  "description": "Opens the inventory and moves the mouse pointer to a Totem of Undying.",
  "environment": "client",
  "entrypoints": {
    "client": ["com.example.totempointer.TotemPointerClient"]
  },
  "depends": {
    "fabricloader": ">=0.16.0",
    "minecraft": "~1.21",
    "java": ">=21",
    "fabric-api": "*"
  }
}
