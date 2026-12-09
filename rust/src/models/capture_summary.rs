// this file is @generated
use super::{capture_mode::CaptureMode, capture_status::CaptureStatus};

/// A Build's capture as the Build shows it (`BuildView.capture`): "Capture · 8 renders · 1
/// finding", "Capture failed", or "Not captured · <why>".
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CaptureSummary {
    /// When the results were kept.
    pub captured_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Why it failed or was not taken, in words.
    pub error: Option<String>,

    /// Check findings over every render.
    pub findings: i32,

    pub mode: CaptureMode,

    /// Screen-states not rendered (no sign-in, no fixture, not found), each with its reason.
    pub not_captured: i32,

    /// Renders taken.
    pub renders: i32,

    /// What the job said of itself (the commit status `yggdrasil/capture`).
    pub report: Option<String>,

    pub requested_at: chrono::DateTime<chrono::Utc>,

    /// Screens rendered.
    pub screens: i32,

    pub status: CaptureStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CaptureSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: i32,
        mode: impl Into<CaptureMode>,
        not_captured: i32,
        renders: i32,
        requested_at: chrono::DateTime<chrono::Utc>,
        screens: i32,
        status: impl Into<CaptureStatus>,
    ) -> Self {
        Self {
            captured_at: None,
            error: None,
            findings,
            mode: mode.into(),
            not_captured,
            renders,
            report: None,
            requested_at,
            screens,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CaptureSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("captured_at")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.required("findings")?;
        let field_3 = fields.required("mode")?;
        let field_4 = fields.required("not_captured")?;
        let field_5 = fields.required("renders")?;
        let field_6 = fields.optional("report")?;
        let field_7 = fields.required("requested_at")?;
        let field_8 = fields.required("screens")?;
        let field_9 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            captured_at: field_0,
            error: field_1,
            findings: field_2,
            mode: field_3,
            not_captured: field_4,
            renders: field_5,
            report: field_6,
            requested_at: field_7,
            screens: field_8,
            status: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CaptureSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "captured_at", &self.captured_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("findings", &self.findings)?;
        out.put("mode", &self.mode)?;
        out.put("not_captured", &self.not_captured)?;
        out.put("renders", &self.renders)?;
        crate::models::codec::put_some(out, "report", &self.report)?;
        out.put("requested_at", &self.requested_at)?;
        out.put("screens", &self.screens)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CaptureSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CaptureSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
