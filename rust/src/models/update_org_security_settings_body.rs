// this file is @generated

/// Request to update organization security settings.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateOrgSecuritySettingsBody {
    pub office_hours_enabled: Option<Option<bool>>,

    pub office_hours_end_utc: Option<Option<String>>,

    pub office_hours_start_utc: Option<Option<String>>,

    pub zero_trust_mode: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateOrgSecuritySettingsBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            office_hours_enabled: None,
            office_hours_end_utc: None,
            office_hours_start_utc: None,
            zero_trust_mode: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `office_hours_enabled`.
    #[must_use]
    pub fn office_hours_enabled(mut self, office_hours_enabled: impl Into<bool>) -> Self {
        self.office_hours_enabled = Some(Some(office_hours_enabled.into()));
        self
    }

    /// Sends `office_hours_enabled` as `null`, clearing it.
    #[must_use]
    pub fn clear_office_hours_enabled(mut self) -> Self {
        self.office_hours_enabled = Some(None);
        self
    }

    /// Sets `office_hours_end_utc`.
    #[must_use]
    pub fn office_hours_end_utc(mut self, office_hours_end_utc: impl Into<String>) -> Self {
        self.office_hours_end_utc = Some(Some(office_hours_end_utc.into()));
        self
    }

    /// Sends `office_hours_end_utc` as `null`, clearing it.
    #[must_use]
    pub fn clear_office_hours_end_utc(mut self) -> Self {
        self.office_hours_end_utc = Some(None);
        self
    }

    /// Sets `office_hours_start_utc`.
    #[must_use]
    pub fn office_hours_start_utc(mut self, office_hours_start_utc: impl Into<String>) -> Self {
        self.office_hours_start_utc = Some(Some(office_hours_start_utc.into()));
        self
    }

    /// Sends `office_hours_start_utc` as `null`, clearing it.
    #[must_use]
    pub fn clear_office_hours_start_utc(mut self) -> Self {
        self.office_hours_start_utc = Some(None);
        self
    }

    /// Sets `zero_trust_mode`.
    #[must_use]
    pub fn zero_trust_mode(mut self, zero_trust_mode: impl Into<bool>) -> Self {
        self.zero_trust_mode = Some(Some(zero_trust_mode.into()));
        self
    }

    /// Sends `zero_trust_mode` as `null`, clearing it.
    #[must_use]
    pub fn clear_zero_trust_mode(mut self) -> Self {
        self.zero_trust_mode = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateOrgSecuritySettingsBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("office_hours_enabled")?;
        let field_1 = fields.nullable("office_hours_end_utc")?;
        let field_2 = fields.nullable("office_hours_start_utc")?;
        let field_3 = fields.nullable("zero_trust_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            office_hours_enabled: field_0,
            office_hours_end_utc: field_1,
            office_hours_start_utc: field_2,
            zero_trust_mode: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateOrgSecuritySettingsBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "office_hours_enabled", &self.office_hours_enabled)?;
        crate::models::codec::put_some(out, "office_hours_end_utc", &self.office_hours_end_utc)?;
        crate::models::codec::put_some(
            out,
            "office_hours_start_utc",
            &self.office_hours_start_utc,
        )?;
        crate::models::codec::put_some(out, "zero_trust_mode", &self.zero_trust_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateOrgSecuritySettingsBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateOrgSecuritySettingsBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
