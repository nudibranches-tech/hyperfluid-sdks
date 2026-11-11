// this file is @generated
use super::extension_ensure::ExtensionEnsure;

/// One entry of the declared list.
#[derive(Clone, Debug, PartialEq)]
pub struct ExtensionRequestItem {
    pub ensure: Option<Option<ExtensionEnsure>>,

    /// An extension of the platform catalog.
    pub name: String,

    /// Version to install or update to; omitted means the image's.
    pub version: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExtensionRequestItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            ensure: None,
            name: name.into(),
            version: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `ensure`.
    #[must_use]
    pub fn ensure(mut self, ensure: impl Into<ExtensionEnsure>) -> Self {
        self.ensure = Some(Some(ensure.into()));
        self
    }

    /// Sends `ensure` as `null`, clearing it.
    #[must_use]
    pub fn clear_ensure(mut self) -> Self {
        self.ensure = Some(None);
        self
    }

    /// Sets `version`.
    #[must_use]
    pub fn version(mut self, version: impl Into<String>) -> Self {
        self.version = Some(Some(version.into()));
        self
    }

    /// Sends `version` as `null`, clearing it.
    #[must_use]
    pub fn clear_version(mut self) -> Self {
        self.version = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ExtensionRequestItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("ensure")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            ensure: field_0,
            name: field_1,
            version: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExtensionRequestItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ensure", &self.ensure)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExtensionRequestItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExtensionRequestItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
