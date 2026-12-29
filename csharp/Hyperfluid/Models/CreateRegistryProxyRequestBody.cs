// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateRegistryProxyRequestBody</c> object.</summary>
public sealed partial record CreateRegistryProxyRequestBody
{
    /// <summary>
    /// Name of a secret of the organization's secret manager holding the
    /// upstream credentials: a <c>json</c> secret <c>{"username": …, "password": …}</c>.
    /// The caller must be allowed to read it, and the upstream must be
    /// <c>https://</c>. Absent: anonymous pulls.
    /// </summary>
    [JsonPropertyName("credentials_secret")]
    public string? CredentialsSecret { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>mirror</c> property.</summary>
    [JsonPropertyName("mirror")]
    public MirrorBody? Mirror { get; init; }

    /// <summary>
    /// Slug of the upstream within this registry (<c>dockerhub</c>, <c>ghcr</c>): the
    /// proxy is served under <c>…/proxy-&lt;name&gt;/</c>. Lowercase DNS label, at most 32
    /// characters, immutable.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>outbound_no_proxy</c> property.</summary>
    [JsonPropertyName("outbound_no_proxy")]
    public string? OutboundNoProxy { get; init; }

    /// <summary>
    /// The site's outbound HTTP proxy, <c>http(s)://host:port</c>, no credentials.
    /// </summary>
    [JsonPropertyName("outbound_proxy_url")]
    public string? OutboundProxyUrl { get; init; }

    /// <summary>
    /// <c>https://</c> URL of the upstream registry API (<c>https://registry-1.docker.io</c>).
    /// </summary>
    [JsonPropertyName("remote_url")]
    public required string RemoteUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateRegistryProxyRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CredentialsSecret, other.CredentialsSecret)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Mirror, other.Mirror)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OutboundNoProxy, other.OutboundNoProxy)
        && global::Hyperfluid.Equality.Equal(OutboundProxyUrl, other.OutboundProxyUrl)
        && global::Hyperfluid.Equality.Equal(RemoteUrl, other.RemoteUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CredentialsSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Mirror));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OutboundNoProxy));
        hash.Add(global::Hyperfluid.Equality.Hash(OutboundProxyUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoteUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
