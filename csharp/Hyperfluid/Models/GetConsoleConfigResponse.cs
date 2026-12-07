// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>GetConsoleConfigResponse</c> object.</summary>
public sealed partial record GetConsoleConfigResponse
{
    /// <summary>The <c>app_version</c> property.</summary>
    [JsonPropertyName("app_version")]
    public required string AppVersion { get; init; }

    /// <summary>
    /// Base domain under which ContainerApp workloads are served
    /// (e.g. <c>"apps.192.168.121.100.nip.io"</c> in dev). <c>None</c> when the platform
    /// has not configured a CaaS apps domain.
    /// </summary>
    /// <remarks>
    /// Platform information only: a client cannot derive a ContainerApp URL
    /// from it, because the operator scopes the app's bare <c>network.host</c> label
    /// with the org and harbor per a platform-wide host naming mode the client
    /// never sees. The serving URL is <c>ContainerApp.status.endpoint</c>, or
    /// <c>status.customDomains[]</c> for a bring-your-own domain.
    /// </remarks>
    [JsonPropertyName("apps_base_domain")]
    public string? AppsBaseDomain { get; init; }

    /// <summary>The <c>bifrost_api_url</c> property.</summary>
    [JsonPropertyName("bifrost_api_url")]
    public required string BifrostApiUrl { get; init; }

    /// <summary>The <c>bifrost_sql_endpoint</c> property.</summary>
    [JsonPropertyName("bifrost_sql_endpoint")]
    public required string BifrostSqlEndpoint { get; init; }

    /// <summary>
    /// Available Ceph zones for DataDock creation.
    /// </summary>
    [JsonPropertyName("ceph_zones")]
    public required IReadOnlyList<CephZoneResponse> CephZones { get; init; }

    /// <summary>
    /// Keycloak client id <c>hfctl</c> signs a user in with (ADR-0082), in the
    /// organization's realm under <c>oidc_base_url</c>. Absent when the platform
    /// does not accept user login from the CLI.
    /// </summary>
    [JsonPropertyName("cli_public_client_id")]
    public string? CliPublicClientId { get; init; }

    /// <summary>
    /// The base domain for the console (e.g., "localhost" for dev, "hyperfluid.app" for prod).
    /// </summary>
    [JsonPropertyName("console_base_domain")]
    public required string ConsoleBaseDomain { get; init; }

    /// <summary>
    /// Full canonical public URL of the console (e.g. "https://console.hyperfluid.cloud").
    /// Lets the frontend show canonical URLs (e.g. the CLI install command) instead
    /// of the org-subdomain origin the user happens to be browsing.
    /// </summary>
    [JsonPropertyName("console_public_url")]
    public required string ConsolePublicUrl { get; init; }

    /// <summary>The <c>console_service_account_client_id</c> property.</summary>
    [JsonPropertyName("console_service_account_client_id")]
    public required string ConsoleServiceAccountClientId { get; init; }

    /// <summary>The <c>custom_domain_target</c> property.</summary>
    [JsonPropertyName("custom_domain_target")]
    public CustomDomainTargetResponse? CustomDomainTarget { get; init; }

    /// <summary>The <c>feature_flags</c> property.</summary>
    [JsonPropertyName("feature_flags")]
    public required IReadOnlyList<ConsoleConfigFeatureFlag> FeatureFlags { get; init; }

    /// <summary>
    /// Public ingress URL of the LLMaaS gateway, shown in copy-paste endpoint
    /// snippets on model detail pages. Empty when the gateway has no public
    /// ingress; the console then falls back to its own origin.
    /// </summary>
    [JsonPropertyName("llm_gateway_public_url")]
    public required string LlmGatewayPublicUrl { get; init; }

    /// <summary>The <c>managed_mail</c> property.</summary>
    [JsonPropertyName("managed_mail")]
    public required ManagedMailConfigResponse ManagedMail { get; init; }

    /// <summary>The <c>oidc_base_url</c> property.</summary>
    [JsonPropertyName("oidc_base_url")]
    public required string OidcBaseUrl { get; init; }

    /// <summary>The <c>oidc_expected_audiences</c> property.</summary>
    [JsonPropertyName("oidc_expected_audiences")]
    public required IReadOnlyList<string> OidcExpectedAudiences { get; init; }

    /// <summary>
    /// Fixed DNS parent workstation previews are served under, e.g.
    /// <c>"ws-preview.example.com"</c> — a preview is then
    /// <c>p-{workstation_id}-{port}.&lt;suffix&gt;</c>. <c>null</c> means previews live one
    /// label under the console host the browser is on, which is what a
    /// single-host console uses; the frontend falls back to
    /// <c>window.location.host</c> there.
    /// </summary>
    [JsonPropertyName("preview_host_suffix")]
    public string? PreviewHostSuffix { get; init; }

    /// <summary>The <c>sapience_api_url</c> property.</summary>
    [JsonPropertyName("sapience_api_url")]
    public required string SapienceApiUrl { get; init; }

    /// <summary>
    /// Public base URL of the port-forward relay (ADR-0062), e.g.
    /// <c>"https://console.example.com"</c>: <c>hfctl port-forward</c> opens
    /// <c>&lt;tunnel_base_url&gt;/tunnel/v1/...</c> on it, as <c>wss://</c>. Absent when port
    /// forwarding is unavailable (the body is then unchanged); a client
    /// that finds none uses the console origin.
    /// </summary>
    [JsonPropertyName("tunnel_base_url")]
    public string? TunnelBaseUrl { get; init; }

    /// <summary>
    /// The volume backup engine runs (ADR-0063): the console shows the environment's Backups
    /// page. Absent means <c>false</c>.
    /// </summary>
    [JsonPropertyName("volume_backups_enabled")]
    public bool? VolumeBackupsEnabled { get; init; }

    /// <summary>The <c>volume_storage_catalogue</c> property.</summary>
    [JsonPropertyName("volume_storage_catalogue")]
    public CatalogueMode? VolumeStorageCatalogue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GetConsoleConfigResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppVersion, other.AppVersion)
        && global::Hyperfluid.Equality.Equal(AppsBaseDomain, other.AppsBaseDomain)
        && global::Hyperfluid.Equality.Equal(BifrostApiUrl, other.BifrostApiUrl)
        && global::Hyperfluid.Equality.Equal(BifrostSqlEndpoint, other.BifrostSqlEndpoint)
        && global::Hyperfluid.Equality.Equal(CephZones, other.CephZones)
        && global::Hyperfluid.Equality.Equal(CliPublicClientId, other.CliPublicClientId)
        && global::Hyperfluid.Equality.Equal(ConsoleBaseDomain, other.ConsoleBaseDomain)
        && global::Hyperfluid.Equality.Equal(ConsolePublicUrl, other.ConsolePublicUrl)
        && global::Hyperfluid.Equality.Equal(ConsoleServiceAccountClientId, other.ConsoleServiceAccountClientId)
        && global::Hyperfluid.Equality.Equal(CustomDomainTarget, other.CustomDomainTarget)
        && global::Hyperfluid.Equality.Equal(FeatureFlags, other.FeatureFlags)
        && global::Hyperfluid.Equality.Equal(LlmGatewayPublicUrl, other.LlmGatewayPublicUrl)
        && global::Hyperfluid.Equality.Equal(ManagedMail, other.ManagedMail)
        && global::Hyperfluid.Equality.Equal(OidcBaseUrl, other.OidcBaseUrl)
        && global::Hyperfluid.Equality.Equal(OidcExpectedAudiences, other.OidcExpectedAudiences)
        && global::Hyperfluid.Equality.Equal(PreviewHostSuffix, other.PreviewHostSuffix)
        && global::Hyperfluid.Equality.Equal(SapienceApiUrl, other.SapienceApiUrl)
        && global::Hyperfluid.Equality.Equal(TunnelBaseUrl, other.TunnelBaseUrl)
        && global::Hyperfluid.Equality.Equal(VolumeBackupsEnabled, other.VolumeBackupsEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeStorageCatalogue, other.VolumeStorageCatalogue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AppsBaseDomain));
        hash.Add(global::Hyperfluid.Equality.Hash(BifrostApiUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(BifrostSqlEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(CephZones));
        hash.Add(global::Hyperfluid.Equality.Hash(CliPublicClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsoleBaseDomain));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsolePublicUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsoleServiceAccountClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(CustomDomainTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(FeatureFlags));
        hash.Add(global::Hyperfluid.Equality.Hash(LlmGatewayPublicUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedMail));
        hash.Add(global::Hyperfluid.Equality.Hash(OidcBaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(OidcExpectedAudiences));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviewHostSuffix));
        hash.Add(global::Hyperfluid.Equality.Hash(SapienceApiUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(TunnelBaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeStorageCatalogue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
