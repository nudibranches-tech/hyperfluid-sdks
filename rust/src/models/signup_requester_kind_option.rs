// this file is @generated

/// One choice of "You are signing up as". Stored, offered publicly and read by
/// the cockpit in this one shape.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignupRequesterKindOption {
    /// Whether picking this option makes the organization name required.
    pub asks_org_name: bool,

    /// Stored on the request as `requester_kind`; stable across renames.
    pub key: String,

    /// 1 to 60 characters.
    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignupRequesterKindOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(asks_org_name: bool, key: impl Into<String>, label: impl Into<String>) -> Self {
        Self {
            asks_org_name,
            key: key.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignupRequesterKindOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("asks_org_name")?;
        let field_1 = fields.required("key")?;
        let field_2 = fields.required("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            asks_org_name: field_0,
            key: field_1,
            label: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignupRequesterKindOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("asks_org_name", &self.asks_org_name)?;
        out.put("key", &self.key)?;
        out.put("label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignupRequesterKindOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignupRequesterKindOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
