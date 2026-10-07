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
/// Body for <c>POST /ontology/action-types/{id}/execute</c> — the caller-supplied
/// values, keyed by parameter <c>api_name</c>. <c>primary_key</c> identifies the target
/// row and is required for <c>modify</c>/<c>delete</c> (ignored for <c>create</c>).
/// </summary>
public sealed partial record ExecuteActionRequest
{
    /// <summary>
    /// <c>parameter api_name -&gt; value</c>. Each key must name a declared parameter.
    /// </summary>
    [JsonPropertyName("parameters")]
    public IReadOnlyDictionary<string, JsonNode>? Parameters { get; init; }

    /// <summary>
    /// Primary-key value of the row to modify/delete (rendered via the PK
    /// property's typed literal). Required for <c>modify</c>/<c>delete</c>.
    /// </summary>
    [JsonPropertyName("primary_key")]
    public string? PrimaryKey { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ExecuteActionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Parameters, other.Parameters)
        && global::Hyperfluid.Equality.Equal(PrimaryKey, other.PrimaryKey)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Parameters));
        hash.Add(global::Hyperfluid.Equality.Hash(PrimaryKey));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
