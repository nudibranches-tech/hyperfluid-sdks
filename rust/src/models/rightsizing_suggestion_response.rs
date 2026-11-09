// this file is @generated
use super::{resource_tier::ResourceTier, rightsizing_direction::RightsizingDirection};

/// The CPU rightsizing suggestion for one app (#3635 measures it, #3636
/// surfaces it). `None` on `ContainerAppCrdSpecResponse` when this app has
/// never been measured, has fewer than 48h of history, or
/// `resource_mode != Advisory` — see [`classify_rightsizing`].
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RightsizingSuggestionResponse {
    pub direction: Option<RightsizingDirection>,

    /// The entitlement this app sold at measurement time — what "sized at"
    /// in the over-sized banner refers to. Deliberately the snapshot the
    /// measurement was actually taken against, not the (possibly since
    /// changed) live `entitlement_cpu_millis` above.
    pub entitlement_cpu_millis_at_measurement: i32,

    /// When the #3635 job last measured this app.
    pub measured_at: chrono::DateTime<chrono::Utc>,

    /// p95 CPU usage over the trailing 7 days, millicores. `None` when the
    /// job ran but the query returned no series.
    pub p95_cpu_millis: Option<f64>,

    pub recommended_at: Option<chrono::DateTime<chrono::Utc>>,

    /// The #3635 policy's last recommended `reserved_vcpu_millis`. `None`
    /// until 48h of history has cleared the guard for this app.
    pub recommended_reserved_cpu_millis: Option<i32>,

    /// The guaranteed reservation the measurement was classified against —
    /// `ResourceTier::cpu_request_millis` for the tier matching
    /// `entitlement_cpu_millis_at_measurement`, under this deployment's
    /// `CaasTierConfig`. What the under-sized banner's "guaranteed only …"
    /// figure is. `None` when `direction` is `None` (nothing was classified,
    /// so there is nothing this number would explain).
    pub reservation_cpu_millis_at_measurement: Option<i32>,

    pub suggested_tier: Option<ResourceTier>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RightsizingSuggestionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        entitlement_cpu_millis_at_measurement: i32,
        measured_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            direction: None,
            entitlement_cpu_millis_at_measurement,
            measured_at,
            p95_cpu_millis: None,
            recommended_at: None,
            recommended_reserved_cpu_millis: None,
            reservation_cpu_millis_at_measurement: None,
            suggested_tier: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RightsizingSuggestionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("direction")?;
        let field_1 = fields.required("entitlement_cpu_millis_at_measurement")?;
        let field_2 = fields.required("measured_at")?;
        let field_3 = fields.optional("p95_cpu_millis")?;
        let field_4 = fields.optional("recommended_at")?;
        let field_5 = fields.optional("recommended_reserved_cpu_millis")?;
        let field_6 = fields.optional("reservation_cpu_millis_at_measurement")?;
        let field_7 = fields.optional("suggested_tier")?;
        let rest = fields.rest()?;
        Ok(Self {
            direction: field_0,
            entitlement_cpu_millis_at_measurement: field_1,
            measured_at: field_2,
            p95_cpu_millis: field_3,
            recommended_at: field_4,
            recommended_reserved_cpu_millis: field_5,
            reservation_cpu_millis_at_measurement: field_6,
            suggested_tier: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RightsizingSuggestionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "direction", &self.direction)?;
        out.put(
            "entitlement_cpu_millis_at_measurement",
            &self.entitlement_cpu_millis_at_measurement,
        )?;
        out.put("measured_at", &self.measured_at)?;
        crate::models::codec::put_some(out, "p95_cpu_millis", &self.p95_cpu_millis)?;
        crate::models::codec::put_some(out, "recommended_at", &self.recommended_at)?;
        crate::models::codec::put_some(
            out,
            "recommended_reserved_cpu_millis",
            &self.recommended_reserved_cpu_millis,
        )?;
        crate::models::codec::put_some(
            out,
            "reservation_cpu_millis_at_measurement",
            &self.reservation_cpu_millis_at_measurement,
        )?;
        crate::models::codec::put_some(out, "suggested_tier", &self.suggested_tier)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RightsizingSuggestionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RightsizingSuggestionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
