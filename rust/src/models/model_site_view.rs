// this file is @generated

/// Wire shape of [`ModelSite`] with the share as a percentage, so the console
/// does not format a fraction.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelSiteView {
    pub backends_ready: i32,

    pub backends_total: i32,

    pub certifications: Vec<String>,

    pub country: Option<String>,

    pub display_name: Option<String>,

    pub home: bool,

    /// Percent of the site's capacity other organizations may hold, 0 to 100.
    pub lendable_percent: Option<i32>,

    pub reachable: bool,

    pub region: Option<String>,

    pub site: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelSiteView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backends_ready: i32,
        backends_total: i32,
        certifications: Vec<String>,
        home: bool,
        reachable: bool,
        site: impl Into<String>,
    ) -> Self {
        Self {
            backends_ready,
            backends_total,
            certifications,
            country: None,
            display_name: None,
            home,
            lendable_percent: None,
            reachable,
            region: None,
            site: site.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelSiteView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backends_ready")?;
        let field_1 = fields.required("backends_total")?;
        let field_2 = fields.required("certifications")?;
        let field_3 = fields.optional("country")?;
        let field_4 = fields.optional("display_name")?;
        let field_5 = fields.required("home")?;
        let field_6 = fields.optional("lendable_percent")?;
        let field_7 = fields.required("reachable")?;
        let field_8 = fields.optional("region")?;
        let field_9 = fields.required("site")?;
        let rest = fields.rest()?;
        Ok(Self {
            backends_ready: field_0,
            backends_total: field_1,
            certifications: field_2,
            country: field_3,
            display_name: field_4,
            home: field_5,
            lendable_percent: field_6,
            reachable: field_7,
            region: field_8,
            site: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelSiteView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backends_ready", &self.backends_ready)?;
        out.put("backends_total", &self.backends_total)?;
        out.put("certifications", &self.certifications)?;
        crate::models::codec::put_some(out, "country", &self.country)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("home", &self.home)?;
        crate::models::codec::put_some(out, "lendable_percent", &self.lendable_percent)?;
        out.put("reachable", &self.reachable)?;
        crate::models::codec::put_some(out, "region", &self.region)?;
        out.put("site", &self.site)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelSiteView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelSiteView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
