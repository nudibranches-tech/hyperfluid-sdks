// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdOriginAppOfAppsVariant {
    pub kind: String,

    pub parent: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdOriginAppOfAppsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(parent: impl Into<String>) -> Self {
        Self {
            kind: "app_of_apps".into(),
            parent: parent.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdOriginAppOfAppsVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("parent")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            parent: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdOriginAppOfAppsVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("parent", &self.parent)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdOriginAppOfAppsVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdOriginAppOfAppsVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
