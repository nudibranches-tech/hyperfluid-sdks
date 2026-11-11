// this file is @generated
use super::extension_phase::ExtensionPhase;

/// The observed state of one extension.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExtensionStatus {
    /// Default version the running image ships.
    pub available_version: Option<String>,

    /// Version installed in the database right now.
    pub installed_version: Option<String>,

    /// Reason, for `failed`.
    pub message: Option<String>,

    pub name: String,

    pub phase: ExtensionPhase,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExtensionStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, phase: impl Into<ExtensionPhase>) -> Self {
        Self {
            available_version: None,
            installed_version: None,
            message: None,
            name: name.into(),
            phase: phase.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExtensionStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("availableVersion")?;
        let field_1 = fields.optional("installedVersion")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("phase")?;
        let rest = fields.rest()?;
        Ok(Self {
            available_version: field_0,
            installed_version: field_1,
            message: field_2,
            name: field_3,
            phase: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExtensionStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "availableVersion", &self.available_version)?;
        crate::models::codec::put_some(out, "installedVersion", &self.installed_version)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExtensionStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExtensionStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
