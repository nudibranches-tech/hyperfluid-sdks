// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    pub kind: String,

    pub name: Option<String>,

    pub namespace: String,

    pub server: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(namespace: impl Into<String>) -> Self {
        Self {
            kind: "destination_outside_environments".into(),
            name: None,
            namespace: namespace.into(),
            server: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("name")?;
        let field_2 = fields.required("namespace")?;
        let field_3 = fields.optional("server")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            namespace: field_2,
            server: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "server", &self.server)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdProjectWarningDestinationOutsideEnvironmentsVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
