// this file is @generated

/// Reference to the harbor (environment/project) this link belongs to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborRef {
    /// Name of the harbor.
    pub name: String,

    /// Namespace of the referenced Harbor CR, the organization control plane
    /// `hf-{org}`. The console always sets it; the operator refuses to reconcile
    /// a CR without it.
    pub namespace: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            name: name.into(),
            namespace: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.optional("namespace")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            namespace: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
