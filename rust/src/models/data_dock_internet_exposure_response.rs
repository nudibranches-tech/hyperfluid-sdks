// this file is @generated
use super::internet_exposure_state::InternetExposureState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockInternetExposureResponse {
    /// What the operator resolves that to — the REQUESTED state. An unset toggle
    /// resolves to `true`, so every Data Dock created before the toggle existed
    /// stays public. Never render a security claim off this alone: it says what
    /// was asked for, not what exists.
    pub desired_exposed: bool,

    /// `DataDockStatus.exposed_to_internet`: what the operator's last successful
    /// reconcile actually left in place. `null` on a dock that has not
    /// reconciled since the field was introduced.
    pub enforced_exposed: Option<bool>,

    /// The spec value as written: `null` when the toggle was never set.
    /// Distinguishing "never set" from "set to true" is what lets the operator
    /// keep a resolved default out of the spec.
    pub expose_to_internet: Option<bool>,

    pub state: InternetExposureState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockInternetExposureResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(desired_exposed: bool, state: impl Into<InternetExposureState>) -> Self {
        Self {
            desired_exposed,
            enforced_exposed: None,
            expose_to_internet: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockInternetExposureResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("desired_exposed")?;
        let field_1 = fields.optional("enforced_exposed")?;
        let field_2 = fields.optional("expose_to_internet")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            desired_exposed: field_0,
            enforced_exposed: field_1,
            expose_to_internet: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockInternetExposureResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("desired_exposed", &self.desired_exposed)?;
        crate::models::codec::put_some(out, "enforced_exposed", &self.enforced_exposed)?;
        crate::models::codec::put_some(out, "expose_to_internet", &self.expose_to_internet)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockInternetExposureResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockInternetExposureResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
