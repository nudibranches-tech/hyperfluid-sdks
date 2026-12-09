// this file is @generated

/// The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in the
/// caller's own Builder workstation while it works, framed through the workstation preview
/// (`/api/dev/workstations/{id}/preview-authorize/{port}`, owner-scoped). Labelled a draft: only
/// Staging and Production run images the platform built.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftPreview {
    /// The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
    /// Builder keeps the app running.
    pub port: i32,

    /// The workstation runs: the port can be asked whether it listens yet.
    pub ready: bool,

    /// The caller's Builder workstation of the product.
    pub workstation_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftPreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(port: i32, ready: bool, workstation_id: uuid::Uuid) -> Self {
        Self {
            port,
            ready,
            workstation_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftPreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("port")?;
        let field_1 = fields.required("ready")?;
        let field_2 = fields.required("workstation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            port: field_0,
            ready: field_1,
            workstation_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftPreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("port", &self.port)?;
        out.put("ready", &self.ready)?;
        out.put("workstation_id", &self.workstation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftPreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftPreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
