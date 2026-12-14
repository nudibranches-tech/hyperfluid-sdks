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
/// One step of a written check, as the console will send it: a record an earlier step made is
/// named in the path between braces.
/// </summary>
public sealed partial record PlannedStep
{
    /// <summary>
    /// The fields the answer must hold, as JSON.
    /// </summary>
    [JsonPropertyName("expect_fields")]
    public string? ExpectFields { get; init; }

    /// <summary>
    /// The Rule that must refuse the call.
    /// </summary>
    [JsonPropertyName("expect_rule")]
    public string? ExpectRule { get; init; }

    /// <summary>The <c>expect_status</c> property.</summary>
    [JsonPropertyName("expect_status")]
    public required int ExpectStatus { get; init; }

    /// <summary>
    /// <c>GET</c>, <c>POST</c> or <c>PATCH</c>.
    /// </summary>
    [JsonPropertyName("method")]
    public required string Method { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>
    /// The JSON body sent; absent on a <c>GET</c>.
    /// </summary>
    [JsonPropertyName("request")]
    public string? Request { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlannedStep? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExpectFields, other.ExpectFields)
        && global::Hyperfluid.Equality.Equal(ExpectRule, other.ExpectRule)
        && global::Hyperfluid.Equality.Equal(ExpectStatus, other.ExpectStatus)
        && global::Hyperfluid.Equality.Equal(Method, other.Method)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Request, other.Request)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectFields));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectRule));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Method));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Request));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
