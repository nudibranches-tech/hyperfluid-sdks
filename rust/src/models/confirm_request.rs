// this file is @generated

/// `POST …/environments/{kind}/decommission` and `…/data/delete`: the confirmation the person
/// typed, `<product slug>/<environment>`.
#[derive(Clone, Debug, PartialEq)]
pub struct ConfirmRequest {
    pub confirm: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConfirmRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(confirm: impl Into<String>) -> Self {
        Self {
            confirm: confirm.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConfirmRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("confirm")?;
        let rest = fields.rest()?;
        Ok(Self {
            confirm: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConfirmRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("confirm", &self.confirm)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConfirmRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConfirmRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
