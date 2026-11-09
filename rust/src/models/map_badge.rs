// this file is @generated
use super::{scan_state::ScanState, workload_kind::WorkloadKind};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MapBadge {
    pub critical: i32,

    pub exposed: bool,

    pub fixable: i32,

    /// `FixableCounts.high` — fixable findings that are specifically
    /// HIGH-severity, mirroring how `high` above is "high-severity,
    /// fixable or not" and `fixable` above is "fixable, any severity". Lets
    /// the map badge show "N fixable highs" without deriving it client-side.
    pub fixable_high: i32,

    pub high: i32,

    pub kind: WorkloadKind,

    pub name: String,

    pub scan_state: ScanState,

    pub severity_max: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MapBadge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical: i32,
        exposed: bool,
        fixable: i32,
        fixable_high: i32,
        high: i32,
        kind: impl Into<WorkloadKind>,
        name: impl Into<String>,
        scan_state: impl Into<ScanState>,
    ) -> Self {
        Self {
            critical,
            exposed,
            fixable,
            fixable_high,
            high,
            kind: kind.into(),
            name: name.into(),
            scan_state: scan_state.into(),
            severity_max: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MapBadge {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical")?;
        let field_1 = fields.required("exposed")?;
        let field_2 = fields.required("fixable")?;
        let field_3 = fields.required("fixable_high")?;
        let field_4 = fields.required("high")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("scan_state")?;
        let field_8 = fields.optional("severity_max")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical: field_0,
            exposed: field_1,
            fixable: field_2,
            fixable_high: field_3,
            high: field_4,
            kind: field_5,
            name: field_6,
            scan_state: field_7,
            severity_max: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MapBadge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical", &self.critical)?;
        out.put("exposed", &self.exposed)?;
        out.put("fixable", &self.fixable)?;
        out.put("fixable_high", &self.fixable_high)?;
        out.put("high", &self.high)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("scan_state", &self.scan_state)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MapBadge {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MapBadge {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
