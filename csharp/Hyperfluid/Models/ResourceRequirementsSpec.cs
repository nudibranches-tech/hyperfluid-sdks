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
/// Resource requests and limits for the container.
/// </summary>
/// <remarks>
/// <c>limits.cpu</c> is intentionally omitted from most defaults: an unset CPU limit
/// avoids CPU throttling (the kernel CFS scheduler throttles containers that
/// hit their quota even when the node has spare capacity). Set it only when you
/// need hard isolation guarantees.
/// </remarks>
public sealed partial record ResourceRequirementsSpec
{
    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public ResourceSpec? Limits { get; init; }

    /// <summary>The <c>requests</c> property.</summary>
    [JsonPropertyName("requests")]
    public ResourceSpec? Requests { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceRequirementsSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(Requests, other.Requests)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(Requests));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
