// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaClientConnectionInfo</c> object.</summary>
public sealed partial record KafkaClientConnectionInfo
{
    /// <summary>The <c>audience</c> property.</summary>
    [JsonPropertyName("audience")]
    public required string Audience { get; init; }

    /// <summary>
    /// The in-cluster listener (<c>security_protocol</c>, <c>sasl_mechanism</c>).
    /// </summary>
    [JsonPropertyName("bootstrap_servers")]
    public string? BootstrapServers { get; init; }

    /// <summary>The <c>cluster_ca_available</c> property.</summary>
    [JsonPropertyName("cluster_ca_available")]
    public required bool ClusterCaAvailable { get; init; }

    /// <summary>
    /// The gateway listener, when the cluster has external access (TLS: <c>SASL_SSL</c> with the
    /// cluster CA, same SASL mechanism).
    /// </summary>
    [JsonPropertyName("external_bootstrap_servers")]
    public string? ExternalBootstrapServers { get; init; }

    /// <summary>
    /// Topics the client may use: a prefixed grant ends with <c>*</c>, full access is <c>*</c>.
    /// </summary>
    [JsonPropertyName("granted_topics")]
    public required IReadOnlyList<string> GrantedTopics { get; init; }

    /// <summary>The <c>sasl_mechanism</c> property.</summary>
    [JsonPropertyName("sasl_mechanism")]
    public required string SaslMechanism { get; init; }

    /// <summary>The <c>security_protocol</c> property.</summary>
    [JsonPropertyName("security_protocol")]
    public required string SecurityProtocol { get; init; }

    /// <summary>
    /// Absent while the client's credentials are not stored yet.
    /// </summary>
    [JsonPropertyName("token_endpoint")]
    public string? TokenEndpoint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaClientConnectionInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Audience, other.Audience)
        && global::Hyperfluid.Equality.Equal(BootstrapServers, other.BootstrapServers)
        && global::Hyperfluid.Equality.Equal(ClusterCaAvailable, other.ClusterCaAvailable)
        && global::Hyperfluid.Equality.Equal(ExternalBootstrapServers, other.ExternalBootstrapServers)
        && global::Hyperfluid.Equality.Equal(GrantedTopics, other.GrantedTopics)
        && global::Hyperfluid.Equality.Equal(SaslMechanism, other.SaslMechanism)
        && global::Hyperfluid.Equality.Equal(SecurityProtocol, other.SecurityProtocol)
        && global::Hyperfluid.Equality.Equal(TokenEndpoint, other.TokenEndpoint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Audience));
        hash.Add(global::Hyperfluid.Equality.Hash(BootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterCaAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalBootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantedTopics));
        hash.Add(global::Hyperfluid.Equality.Hash(SaslMechanism));
        hash.Add(global::Hyperfluid.Equality.Hash(SecurityProtocol));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
