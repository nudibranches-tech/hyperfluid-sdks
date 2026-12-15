// this file is @generated
use super::storage_check_kind::StorageCheckKind;

/// Whether a part of the organization's storage works. Carries no reason or
/// message: those name internals (secrets, identities) the tenant must not see.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StorageCheck {
    pub check: StorageCheckKind,

    pub ok: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(check: impl Into<StorageCheckKind>, ok: bool) -> Self {
        Self {
            check: check.into(),
            ok,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StorageCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("check")?;
        let field_1 = fields.required("ok")?;
        let rest = fields.rest()?;
        Ok(Self {
            check: field_0,
            ok: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StorageCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("check", &self.check)?;
        out.put("ok", &self.ok)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StorageCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StorageCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
