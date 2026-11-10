// this file is @generated
use super::runtime_alert_priority::RuntimeAlertPriority;

/// One Falco detection, after redaction, dedup and attribution — the shape
/// actually persisted. Fields Falco's `output_fields` may omit (rule
/// dependent — see falcosidekick's own docs) are `Option`; forcing them
/// non-optional would make ingestion brittle to Falco's own rule authoring.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuntimeSecurityAlertLog {
    pub container_id: Option<String>,

    pub container_image: Option<String>,

    pub falco_uuid: Option<String>,

    pub first_seen: chrono::DateTime<chrono::Utc>,

    pub harbor_id: Option<uuid::Uuid>,

    /// `true` when the namespace resolver (D3) placed this alert in a
    /// platform namespace rather than a tenant one — distinct from
    /// unattributed (no organization AND `is_platform_namespace == false`).
    pub is_platform_namespace: bool,

    pub last_seen: chrono::DateTime<chrono::Utc>,

    pub namespace: Option<String>,

    pub node: String,

    /// Repeats collapsed by the ingestion dedup window (D4). `1` when unique.
    pub occurrences: i32,

    /// Falco's rendered message, **after the D4 scrubber** — never verbatim.
    pub output: String,

    pub pod: Option<String>,

    pub priority: RuntimeAlertPriority,

    pub process: Option<String>,

    /// Scrubbed and length-capped before storage — see
    /// `runtime_security::redact`. Never verbatim.
    pub process_cmdline: Option<String>,

    pub rule: String,

    /// `"syscall"` today; `"k8s_audit"` once that plugin lands (phase 2).
    pub source: String,

    pub tags: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuntimeSecurityAlertLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        first_seen: chrono::DateTime<chrono::Utc>,
        is_platform_namespace: bool,
        last_seen: chrono::DateTime<chrono::Utc>,
        node: impl Into<String>,
        occurrences: i32,
        output: impl Into<String>,
        priority: impl Into<RuntimeAlertPriority>,
        rule: impl Into<String>,
        source: impl Into<String>,
        tags: Vec<String>,
    ) -> Self {
        Self {
            container_id: None,
            container_image: None,
            falco_uuid: None,
            first_seen,
            harbor_id: None,
            is_platform_namespace,
            last_seen,
            namespace: None,
            node: node.into(),
            occurrences,
            output: output.into(),
            pod: None,
            priority: priority.into(),
            process: None,
            process_cmdline: None,
            rule: rule.into(),
            source: source.into(),
            tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuntimeSecurityAlertLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("container_id")?;
        let field_1 = fields.optional("container_image")?;
        let field_2 = fields.optional("falco_uuid")?;
        let field_3 = fields.required("first_seen")?;
        let field_4 = fields.optional("harbor_id")?;
        let field_5 = fields.required("is_platform_namespace")?;
        let field_6 = fields.required("last_seen")?;
        let field_7 = fields.optional("namespace")?;
        let field_8 = fields.required("node")?;
        let field_9 = fields.required("occurrences")?;
        let field_10 = fields.required("output")?;
        let field_11 = fields.optional("pod")?;
        let field_12 = fields.required("priority")?;
        let field_13 = fields.optional("process")?;
        let field_14 = fields.optional("process_cmdline")?;
        let field_15 = fields.required("rule")?;
        let field_16 = fields.required("source")?;
        let field_17 = fields.required("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            container_id: field_0,
            container_image: field_1,
            falco_uuid: field_2,
            first_seen: field_3,
            harbor_id: field_4,
            is_platform_namespace: field_5,
            last_seen: field_6,
            namespace: field_7,
            node: field_8,
            occurrences: field_9,
            output: field_10,
            pod: field_11,
            priority: field_12,
            process: field_13,
            process_cmdline: field_14,
            rule: field_15,
            source: field_16,
            tags: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuntimeSecurityAlertLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "container_id", &self.container_id)?;
        crate::models::codec::put_some(out, "container_image", &self.container_image)?;
        crate::models::codec::put_some(out, "falco_uuid", &self.falco_uuid)?;
        out.put("first_seen", &self.first_seen)?;
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        out.put("is_platform_namespace", &self.is_platform_namespace)?;
        out.put("last_seen", &self.last_seen)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        out.put("node", &self.node)?;
        out.put("occurrences", &self.occurrences)?;
        out.put("output", &self.output)?;
        crate::models::codec::put_some(out, "pod", &self.pod)?;
        out.put("priority", &self.priority)?;
        crate::models::codec::put_some(out, "process", &self.process)?;
        crate::models::codec::put_some(out, "process_cmdline", &self.process_cmdline)?;
        out.put("rule", &self.rule)?;
        out.put("source", &self.source)?;
        out.put("tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuntimeSecurityAlertLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuntimeSecurityAlertLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
