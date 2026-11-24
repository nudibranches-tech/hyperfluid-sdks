// this file is @generated
use super::config_applied_state::ConfigAppliedState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConfigAppliedView {
    /// The operator's message, in its own words.
    pub message: Option<String>,

    /// The operator's reason code (`CapabilityMissing`, `VersioningNotOpen`,
    /// `InvalidConfig`, `UnknownStorageClass`, `ObjectLockNotOpen`,
    /// `ObjectLockNotEnabledAtCreation`, `<Kind>NotApplied`, `QuotaNotApplied`,
    /// `BackendNotReady`...). Absent when nothing names one.
    pub reason: Option<String>,

    pub state: ConfigAppliedState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConfigAppliedView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<ConfigAppliedState>) -> Self {
        Self {
            message: None,
            reason: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConfigAppliedView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("message")?;
        let field_1 = fields.optional("reason")?;
        let field_2 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            reason: field_1,
            state: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConfigAppliedView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConfigAppliedView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConfigAppliedView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
