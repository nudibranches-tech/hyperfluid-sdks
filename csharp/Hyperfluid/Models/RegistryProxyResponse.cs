// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RegistryProxyResponse</c> object.</summary>
public sealed partial record RegistryProxyResponse
{
    /// <summary>The <c>credentials_secret</c> property.</summary>
    [JsonPropertyName("credentials_secret")]
    public string? CredentialsSecret { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>
    /// Why the proxy is not ready, or its last status message.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>mirror</c> property.</summary>
    [JsonPropertyName("mirror")]
    public MirrorStateResponse? Mirror { get; init; }

    /// <summary>
    /// The upstream slug, the key of every proxy route.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>outbound_proxy_url</c> property.</summary>
    [JsonPropertyName("outbound_proxy_url")]
    public string? OutboundProxyUrl { get; init; }

    /// <summary>
    /// The reference prefix clients pull through, once the proxy is ready:
    /// <c>&lt;org&gt;.rg.&lt;base&gt;/&lt;harbor&gt;/proxy-&lt;name&gt;/</c>.
    /// </summary>
    [JsonPropertyName("pull_prefix")]
    public string? PullPrefix { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>
    /// Host the upstream's images are named with (<c>docker.io</c>), once the proxy is ready.
    /// </summary>
    [JsonPropertyName("reference_host")]
    public string? ReferenceHost { get; init; }

    /// <summary>The <c>remote_url</c> property.</summary>
    [JsonPropertyName("remote_url")]
    public required string RemoteUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryProxyResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CredentialsSecret, other.CredentialsSecret)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Mirror, other.Mirror)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OutboundProxyUrl, other.OutboundProxyUrl)
        && global::Hyperfluid.Equality.Equal(PullPrefix, other.PullPrefix)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(ReferenceHost, other.ReferenceHost)
        && global::Hyperfluid.Equality.Equal(RemoteUrl, other.RemoteUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CredentialsSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Mirror));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OutboundProxyUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(PullPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(ReferenceHost));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoteUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
