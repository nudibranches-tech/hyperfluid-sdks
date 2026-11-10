// this file is @generated

/// One signal's effective thresholds. `*_is_override` tells the UI whether it
/// is showing a platform default or the org's own value, so "reset to default"
/// can be offered only when it means something.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignalThresholdsDto {
    pub critical_is_override: bool,

    pub critical_pct: i32,

    /// `pvc_disk` | `bucket_quota` | `storage_limit`. `cfs_throttling` never appears here — its
    /// threshold is fixed platform-wide (see `AlertSignal::is_overridable`).
    pub signal: String,

    pub warning_is_override: bool,

    pub warning_pct: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignalThresholdsDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical_is_override: bool,
        critical_pct: i32,
        signal: impl Into<String>,
        warning_is_override: bool,
        warning_pct: i32,
    ) -> Self {
        Self {
            critical_is_override,
            critical_pct,
            signal: signal.into(),
            warning_is_override,
            warning_pct,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignalThresholdsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical_is_override")?;
        let field_1 = fields.required("critical_pct")?;
        let field_2 = fields.required("signal")?;
        let field_3 = fields.required("warning_is_override")?;
        let field_4 = fields.required("warning_pct")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical_is_override: field_0,
            critical_pct: field_1,
            signal: field_2,
            warning_is_override: field_3,
            warning_pct: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignalThresholdsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical_is_override", &self.critical_is_override)?;
        out.put("critical_pct", &self.critical_pct)?;
        out.put("signal", &self.signal)?;
        out.put("warning_is_override", &self.warning_is_override)?;
        out.put("warning_pct", &self.warning_pct)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignalThresholdsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignalThresholdsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
