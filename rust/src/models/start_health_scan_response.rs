// this file is @generated
use super::iceberg_health_scan::IcebergHealthScan;

/// Result of asking for a sweep.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StartHealthScanResponse {
    pub scan: IcebergHealthScan,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StartHealthScanResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(scan: IcebergHealthScan) -> Self {
        Self {
            scan,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StartHealthScanResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("scan")?;
        let rest = fields.rest()?;
        Ok(Self {
            scan: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StartHealthScanResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("scan", &self.scan)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StartHealthScanResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StartHealthScanResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
