// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One custom egress host: a public host name or IP literal, and the TCP
/// ports task pods may open to it.
/// </summary>
public sealed partial record AirflowEgressHostRequest
{
    /// <summary>
    /// A public host name or a public IP literal, without scheme, user, port
    /// or path. Wildcards are refused.
    /// </summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>
    /// 1 to 5 distinct TCP ports (1-65535), no ranges.
    /// </summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<long> Ports { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowEgressHostRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
