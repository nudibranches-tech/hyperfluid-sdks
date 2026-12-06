// this file is @generated
use super::principal_ref::PrincipalRef;

/// The role of an accepted invitation.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessOriginInvitationVariant {
    pub at: Option<chrono::DateTime<chrono::Utc>>,

    pub by: Option<PrincipalRef>,

    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessOriginInvitationVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            at: None,
            by: None,
            kind: "invitation".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessOriginInvitationVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            kind: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessOriginInvitationVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessOriginInvitationVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessOriginInvitationVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `invitation`.
impl Default for AccessOriginInvitationVariant {
    fn default() -> Self {
        Self {
            at: Default::default(),
            by: Default::default(),
            kind: "invitation".into(),
            extra: serde_json::Map::new(),
        }
    }
}
