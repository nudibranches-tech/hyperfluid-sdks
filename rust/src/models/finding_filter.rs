// this file is @generated
use super::{risk_class::RiskClass, severity::Severity};

/// Which findings count. A finding counts when it passes every filter set.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct FindingFilter {
    /// The finding has at least one of these classes.
    pub classes_any: Option<Vec<RiskClass>>,

    /// Only findings a fixed version exists for.
    pub fixable_only: Option<bool>,

    /// Only known-exploited (CISA KEV) findings.
    pub kev_only: Option<bool>,

    /// CVSS base score at least this (0–10).
    pub min_cvss: Option<f64>,

    /// EPSS probability at least this (0–1).
    pub min_epss: Option<f64>,

    pub min_severity: Option<Severity>,

    /// Only findings published more than this many days ago (the fix SLA).
    pub older_than_days: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FindingFilter {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            classes_any: None,
            fixable_only: None,
            kev_only: None,
            min_cvss: None,
            min_epss: None,
            min_severity: None,
            older_than_days: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `classes_any`.
    #[must_use]
    pub fn classes_any(mut self, classes_any: impl Into<Vec<RiskClass>>) -> Self {
        self.classes_any = Some(classes_any.into());
        self
    }

    /// Sets `fixable_only`.
    #[must_use]
    pub fn fixable_only(mut self, fixable_only: impl Into<bool>) -> Self {
        self.fixable_only = Some(fixable_only.into());
        self
    }

    /// Sets `kev_only`.
    #[must_use]
    pub fn kev_only(mut self, kev_only: impl Into<bool>) -> Self {
        self.kev_only = Some(kev_only.into());
        self
    }

    /// Sets `min_cvss`.
    #[must_use]
    pub fn min_cvss(mut self, min_cvss: impl Into<f64>) -> Self {
        self.min_cvss = Some(min_cvss.into());
        self
    }

    /// Sets `min_epss`.
    #[must_use]
    pub fn min_epss(mut self, min_epss: impl Into<f64>) -> Self {
        self.min_epss = Some(min_epss.into());
        self
    }

    /// Sets `min_severity`.
    #[must_use]
    pub fn min_severity(mut self, min_severity: impl Into<Severity>) -> Self {
        self.min_severity = Some(min_severity.into());
        self
    }

    /// Sets `older_than_days`.
    #[must_use]
    pub fn older_than_days(mut self, older_than_days: impl Into<i32>) -> Self {
        self.older_than_days = Some(older_than_days.into());
        self
    }
}

impl crate::models::codec::Decode for FindingFilter {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("classes_any")?;
        let field_1 = fields.optional("fixable_only")?;
        let field_2 = fields.optional("kev_only")?;
        let field_3 = fields.optional("min_cvss")?;
        let field_4 = fields.optional("min_epss")?;
        let field_5 = fields.optional("min_severity")?;
        let field_6 = fields.optional("older_than_days")?;
        let rest = fields.rest()?;
        Ok(Self {
            classes_any: field_0,
            fixable_only: field_1,
            kev_only: field_2,
            min_cvss: field_3,
            min_epss: field_4,
            min_severity: field_5,
            older_than_days: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FindingFilter {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "classes_any", &self.classes_any)?;
        crate::models::codec::put_some(out, "fixable_only", &self.fixable_only)?;
        crate::models::codec::put_some(out, "kev_only", &self.kev_only)?;
        crate::models::codec::put_some(out, "min_cvss", &self.min_cvss)?;
        crate::models::codec::put_some(out, "min_epss", &self.min_epss)?;
        crate::models::codec::put_some(out, "min_severity", &self.min_severity)?;
        crate::models::codec::put_some(out, "older_than_days", &self.older_than_days)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FindingFilter {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FindingFilter {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
