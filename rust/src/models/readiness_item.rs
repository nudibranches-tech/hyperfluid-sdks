// this file is @generated
use super::readiness_fix::ReadinessFix;

/// One thing the environment still needs before an app goes from a need to a running build.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ReadinessItem {
    /// Starting is pointless while it holds: no app could be built.
    pub blocking: bool,

    /// The caller may fix it themselves, at `fix`. Otherwise they ask an administrator.
    pub can_fix: bool,

    /// When the model was last checked, for a model item.
    pub checked_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `model_not_configured`, `model_auth_failed`, `model_secret_missing`, `model_not_ready`,
    /// `model_unsupported`, `model_unchecked`, `forge_missing`, `forge_unchecked`,
    /// `workstation_permission_missing`, `runner_permission_missing`, `rights_unchecked`,
    /// `unavailable`…
    pub code: String,

    pub fix: Option<ReadinessFix>,

    /// The plain sentence, in English: the console says its own, by code.
    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ReadinessItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        blocking: bool,
        can_fix: bool,
        code: impl Into<String>,
        text: impl Into<String>,
    ) -> Self {
        Self {
            blocking,
            can_fix,
            checked_at: None,
            code: code.into(),
            fix: None,
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ReadinessItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blocking")?;
        let field_1 = fields.required("can_fix")?;
        let field_2 = fields.optional("checked_at")?;
        let field_3 = fields.required("code")?;
        let field_4 = fields.optional("fix")?;
        let field_5 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            blocking: field_0,
            can_fix: field_1,
            checked_at: field_2,
            code: field_3,
            fix: field_4,
            text: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ReadinessItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blocking", &self.blocking)?;
        out.put("can_fix", &self.can_fix)?;
        crate::models::codec::put_some(out, "checked_at", &self.checked_at)?;
        out.put("code", &self.code)?;
        crate::models::codec::put_some(out, "fix", &self.fix)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ReadinessItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ReadinessItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
