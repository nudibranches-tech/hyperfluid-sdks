// this file is @generated
use super::declared_link::DeclaredLink;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DeclaredNetwork {
    pub egress_policy: bool,

    pub exposed: bool,

    pub exposure_hosts: Vec<String>,

    pub ingress_policy: bool,

    pub links_in: Vec<DeclaredLink>,

    pub links_out: Vec<DeclaredLink>,

    pub network_isolation: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DeclaredNetwork {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        egress_policy: bool,
        exposed: bool,
        exposure_hosts: Vec<String>,
        ingress_policy: bool,
        links_in: Vec<DeclaredLink>,
        links_out: Vec<DeclaredLink>,
    ) -> Self {
        Self {
            egress_policy,
            exposed,
            exposure_hosts,
            ingress_policy,
            links_in,
            links_out,
            network_isolation: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DeclaredNetwork {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("egress_policy")?;
        let field_1 = fields.required("exposed")?;
        let field_2 = fields.required("exposure_hosts")?;
        let field_3 = fields.required("ingress_policy")?;
        let field_4 = fields.required("links_in")?;
        let field_5 = fields.required("links_out")?;
        let field_6 = fields.optional("network_isolation")?;
        let rest = fields.rest()?;
        Ok(Self {
            egress_policy: field_0,
            exposed: field_1,
            exposure_hosts: field_2,
            ingress_policy: field_3,
            links_in: field_4,
            links_out: field_5,
            network_isolation: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DeclaredNetwork {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("egress_policy", &self.egress_policy)?;
        out.put("exposed", &self.exposed)?;
        out.put("exposure_hosts", &self.exposure_hosts)?;
        out.put("ingress_policy", &self.ingress_policy)?;
        out.put("links_in", &self.links_in)?;
        out.put("links_out", &self.links_out)?;
        crate::models::codec::put_some(out, "network_isolation", &self.network_isolation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DeclaredNetwork {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DeclaredNetwork {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
