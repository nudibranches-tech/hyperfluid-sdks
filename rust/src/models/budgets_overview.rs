// this file is @generated
use super::{
    model_service_class::ModelServiceClass, off_peak_state::OffPeakState, scope_budget::ScopeBudget,
};

/// `GET .../sapience/budgets`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BudgetsOverview {
    /// The class the organization gets on a model whose policy does not list it.
    pub default_class: String,

    /// Month budgets are enforced (D7). Month limits are listed either way.
    pub enforce_monthly: bool,

    pub models: Vec<ModelServiceClass>,

    /// First instant of the next calendar month.
    pub month_end: chrono::DateTime<chrono::Utc>,

    /// First instant of the current calendar month.
    pub month_start: chrono::DateTime<chrono::Utc>,

    pub off_peak: OffPeakState,

    /// The organization may use off-peak-only keys and earn the discount.
    pub offpeak_eligible: bool,

    pub scopes: Vec<ScopeBudget>,

    /// First instant of the next slot.
    pub slot_end: chrono::DateTime<chrono::Utc>,

    /// First instant of the current 2h slot.
    pub slot_start: chrono::DateTime<chrono::Utc>,

    /// IANA name of the platform time zone the slots and the month follow.
    pub time_zone: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BudgetsOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_class: impl Into<String>,
        enforce_monthly: bool,
        models: Vec<ModelServiceClass>,
        month_end: chrono::DateTime<chrono::Utc>,
        month_start: chrono::DateTime<chrono::Utc>,
        off_peak: OffPeakState,
        offpeak_eligible: bool,
        scopes: Vec<ScopeBudget>,
        slot_end: chrono::DateTime<chrono::Utc>,
        slot_start: chrono::DateTime<chrono::Utc>,
        time_zone: impl Into<String>,
    ) -> Self {
        Self {
            default_class: default_class.into(),
            enforce_monthly,
            models,
            month_end,
            month_start,
            off_peak,
            offpeak_eligible,
            scopes,
            slot_end,
            slot_start,
            time_zone: time_zone.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BudgetsOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("default_class")?;
        let field_1 = fields.required("enforce_monthly")?;
        let field_2 = fields.required("models")?;
        let field_3 = fields.required("month_end")?;
        let field_4 = fields.required("month_start")?;
        let field_5 = fields.required("off_peak")?;
        let field_6 = fields.required("offpeak_eligible")?;
        let field_7 = fields.required("scopes")?;
        let field_8 = fields.required("slot_end")?;
        let field_9 = fields.required("slot_start")?;
        let field_10 = fields.required("time_zone")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_class: field_0,
            enforce_monthly: field_1,
            models: field_2,
            month_end: field_3,
            month_start: field_4,
            off_peak: field_5,
            offpeak_eligible: field_6,
            scopes: field_7,
            slot_end: field_8,
            slot_start: field_9,
            time_zone: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BudgetsOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("default_class", &self.default_class)?;
        out.put("enforce_monthly", &self.enforce_monthly)?;
        out.put("models", &self.models)?;
        out.put("month_end", &self.month_end)?;
        out.put("month_start", &self.month_start)?;
        out.put("off_peak", &self.off_peak)?;
        out.put("offpeak_eligible", &self.offpeak_eligible)?;
        out.put("scopes", &self.scopes)?;
        out.put("slot_end", &self.slot_end)?;
        out.put("slot_start", &self.slot_start)?;
        out.put("time_zone", &self.time_zone)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BudgetsOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BudgetsOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
