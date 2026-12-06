// this file is @generated
use super::{
    availability_state::AvailabilityState, load_cell::LoadCell, off_peak_window::OffPeakWindow,
    own_usage_cell::OwnUsageCell,
};

/// `GET .../sapience/availability` answer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Availability {
    /// 7 x 24 cells at most; empty on `no_capacity_data`.
    pub load: Vec<LoadCell>,

    pub model: String,

    /// The discount a call to this model earns off-peak, percent (the model's
    /// own, or the platform's). Zero when the model is switched off.
    pub off_peak_discount_percent: i32,

    /// Off-peak windows of the next 7 days. Empty when the schedule is off.
    pub off_peak_windows: Vec<OffPeakWindow>,

    pub own_usage: Vec<OwnUsageCell>,

    pub state: AvailabilityState,

    pub time_zone: String,

    pub window_days: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Availability {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        load: Vec<LoadCell>,
        model: impl Into<String>,
        off_peak_discount_percent: i32,
        off_peak_windows: Vec<OffPeakWindow>,
        own_usage: Vec<OwnUsageCell>,
        state: impl Into<AvailabilityState>,
        time_zone: impl Into<String>,
        window_days: i64,
    ) -> Self {
        Self {
            load,
            model: model.into(),
            off_peak_discount_percent,
            off_peak_windows,
            own_usage,
            state: state.into(),
            time_zone: time_zone.into(),
            window_days,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Availability {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("load")?;
        let field_1 = fields.required("model")?;
        let field_2 = fields.required("off_peak_discount_percent")?;
        let field_3 = fields.required("off_peak_windows")?;
        let field_4 = fields.required("own_usage")?;
        let field_5 = fields.required("state")?;
        let field_6 = fields.required("time_zone")?;
        let field_7 = fields.required("window_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            load: field_0,
            model: field_1,
            off_peak_discount_percent: field_2,
            off_peak_windows: field_3,
            own_usage: field_4,
            state: field_5,
            time_zone: field_6,
            window_days: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Availability {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("load", &self.load)?;
        out.put("model", &self.model)?;
        out.put("off_peak_discount_percent", &self.off_peak_discount_percent)?;
        out.put("off_peak_windows", &self.off_peak_windows)?;
        out.put("own_usage", &self.own_usage)?;
        out.put("state", &self.state)?;
        out.put("time_zone", &self.time_zone)?;
        out.put("window_days", &self.window_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Availability {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Availability {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
