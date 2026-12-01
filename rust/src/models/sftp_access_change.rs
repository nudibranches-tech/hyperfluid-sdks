// this file is @generated
use super::sftp_access_setting::SftpAccessSetting;

/// An account's access, before and after a change.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpAccessChange {
    pub current: SftpAccessSetting,

    pub previous: SftpAccessSetting,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpAccessChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        current: impl Into<SftpAccessSetting>,
        previous: impl Into<SftpAccessSetting>,
    ) -> Self {
        Self {
            current: current.into(),
            previous: previous.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpAccessChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("current")?;
        let field_1 = fields.required("previous")?;
        let rest = fields.rest()?;
        Ok(Self {
            current: field_0,
            previous: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpAccessChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("current", &self.current)?;
        out.put("previous", &self.previous)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpAccessChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpAccessChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
