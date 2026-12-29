// this file is @generated

/// The objects a person picked in one folder, exported as one zip. Zip entry names are the keys minus `base_prefix`, so a picked folder
/// keeps its tree.
#[derive(Clone, Debug, PartialEq)]
pub struct ArchiveSelection {
    /// The folder the person is in: `""` or a value ending in `/`.
    pub base_prefix: String,

    /// Objects, each under `base_prefix`.
    pub keys: Option<Vec<String>>,

    /// Folders, each under `base_prefix` and ending in `/`.
    pub prefixes: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveSelection {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(base_prefix: impl Into<String>) -> Self {
        Self {
            base_prefix: base_prefix.into(),
            keys: None,
            prefixes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `keys`.
    #[must_use]
    pub fn keys(mut self, keys: impl Into<Vec<String>>) -> Self {
        self.keys = Some(keys.into());
        self
    }

    /// Sets `prefixes`.
    #[must_use]
    pub fn prefixes(mut self, prefixes: impl Into<Vec<String>>) -> Self {
        self.prefixes = Some(prefixes.into());
        self
    }
}

impl crate::models::codec::Decode for ArchiveSelection {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("base_prefix")?;
        let field_1 = fields.optional("keys")?;
        let field_2 = fields.optional("prefixes")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_prefix: field_0,
            keys: field_1,
            prefixes: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveSelection {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("base_prefix", &self.base_prefix)?;
        crate::models::codec::put_some(out, "keys", &self.keys)?;
        crate::models::codec::put_some(out, "prefixes", &self.prefixes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveSelection {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveSelection {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
