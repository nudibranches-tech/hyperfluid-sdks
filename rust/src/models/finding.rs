// this file is @generated

/// One compacted finding — the shape both `compact_findings` callers (the
/// console's `WorkloadVulnerability` DTO, and any future consumer) mirror.
///
/// The scoring fields (ADR-0055 §1) are optional on the wire: rows written
/// before they existed, and scanners that do not report them, read back as
/// `None`/empty rather than failing to deserialize.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Finding {
    /// Highest relevant CVSS base score (v4 or v3), see
    /// [`crate::workload_security::scan_report`] for the source order.
    pub cvss_score: Option<f64>,

    /// The vector that score came from, e.g. `CVSS:3.1/AV:N/AC:L/PR:N/…`.
    pub cvss_vector: Option<String>,

    /// `CWE-<n>` identifiers, as the scanner reports them.
    pub cwe_ids: Option<Vec<String>>,

    /// Longer free text, kept short: the RCE classifier reads it when there is
    /// no CWE (Grype).
    pub description: Option<String>,

    /// FIRST EPSS probability, when the scanner reports one (Grype).
    pub epss: Option<f64>,

    pub fixed_version: Option<String>,

    /// `VulnerabilityID`, e.g. `CVE-2024-12345`.
    pub id: String,

    pub installed_version: String,

    /// Known exploited, when the scanner itself says so (Grype). The console
    /// also joins its own CISA KEV copy at evaluation time.
    pub kev: Option<bool>,

    pub pkg_name: String,

    pub primary_url: Option<String>,

    pub published_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Canonical UPPERCASE severity token.
    pub severity: String,

    /// The scanned `Target` (e.g. the layer or lockfile) this finding came
    /// from — the enclosing `Results[]` entry's `Target`, not per-finding.
    pub target: String,

    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Finding {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        installed_version: impl Into<String>,
        pkg_name: impl Into<String>,
        severity: impl Into<String>,
        target: impl Into<String>,
    ) -> Self {
        Self {
            cvss_score: None,
            cvss_vector: None,
            cwe_ids: None,
            description: None,
            epss: None,
            fixed_version: None,
            id: id.into(),
            installed_version: installed_version.into(),
            kev: None,
            pkg_name: pkg_name.into(),
            primary_url: None,
            published_at: None,
            severity: severity.into(),
            target: target.into(),
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Finding {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cvss_score")?;
        let field_1 = fields.optional("cvss_vector")?;
        let field_2 = fields.optional("cwe_ids")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.optional("epss")?;
        let field_5 = fields.optional("fixed_version")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.required("installed_version")?;
        let field_8 = fields.optional("kev")?;
        let field_9 = fields.required("pkg_name")?;
        let field_10 = fields.optional("primary_url")?;
        let field_11 = fields.optional("published_at")?;
        let field_12 = fields.required("severity")?;
        let field_13 = fields.required("target")?;
        let field_14 = fields.optional("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            cvss_score: field_0,
            cvss_vector: field_1,
            cwe_ids: field_2,
            description: field_3,
            epss: field_4,
            fixed_version: field_5,
            id: field_6,
            installed_version: field_7,
            kev: field_8,
            pkg_name: field_9,
            primary_url: field_10,
            published_at: field_11,
            severity: field_12,
            target: field_13,
            title: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Finding {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cvss_score", &self.cvss_score)?;
        crate::models::codec::put_some(out, "cvss_vector", &self.cvss_vector)?;
        crate::models::codec::put_some(out, "cwe_ids", &self.cwe_ids)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "epss", &self.epss)?;
        crate::models::codec::put_some(out, "fixed_version", &self.fixed_version)?;
        out.put("id", &self.id)?;
        out.put("installed_version", &self.installed_version)?;
        crate::models::codec::put_some(out, "kev", &self.kev)?;
        out.put("pkg_name", &self.pkg_name)?;
        crate::models::codec::put_some(out, "primary_url", &self.primary_url)?;
        crate::models::codec::put_some(out, "published_at", &self.published_at)?;
        out.put("severity", &self.severity)?;
        out.put("target", &self.target)?;
        crate::models::codec::put_some(out, "title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Finding {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Finding {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
