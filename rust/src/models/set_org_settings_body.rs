// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetOrgSettingsBody {
    pub scan_interval_hours: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetOrgSettingsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            scan_interval_hours: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scan_interval_hours`.
    #[must_use]
    pub fn scan_interval_hours(mut self, scan_interval_hours: impl Into<i32>) -> Self {
        self.scan_interval_hours = Some(Some(scan_interval_hours.into()));
        self
    }

    /// Sends `scan_interval_hours` as `null`, clearing it.
    #[must_use]
    pub fn clear_scan_interval_hours(mut self) -> Self {
        self.scan_interval_hours = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetOrgSettingsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("scan_interval_hours")?;
        let rest = fields.rest()?;
        Ok(Self {
            scan_interval_hours: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetOrgSettingsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "scan_interval_hours", &self.scan_interval_hours)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetOrgSettingsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetOrgSettingsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
