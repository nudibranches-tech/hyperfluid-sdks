// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>LogEntryDto</c> object.</summary>
public sealed partial record LogEntryDto
{
    /// <summary>The <c>container</c> property.</summary>
    [JsonPropertyName("container")]
    public string? Container { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public required string Message { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public string? Namespace { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public string? Pod { get; init; }

    /// <summary>
    /// <c>stdout</c> | <c>stderr</c>.
    /// </summary>
    [JsonPropertyName("stream")]
    public string? Stream { get; init; }

    /// <summary>
    /// RFC3339 timestamp.
    /// </summary>
    [JsonPropertyName("ts")]
    public required string Ts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LogEntryDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Container, other.Container)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(Stream, other.Stream)
        && global::Hyperfluid.Equality.Equal(Ts, other.Ts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Container));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(Stream));
        hash.Add(global::Hyperfluid.Equality.Hash(Ts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
