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
/// A natural-language question about the org's ontology. The assistant is
/// grounded ONLY on the semantic definitions (object types, properties, links,
/// actions) — pure console-DB metadata, no Trino — so it can answer "how do
/// Patient and Encounter relate?" or "what can I do to an Encounter?" and point
/// the user at the right object type / action to open next. It resolves no
/// instances itself; navigating to real rows stays the (JWT-governed) instance
/// layer's job.
/// </summary>
public sealed partial record AssistantRequest
{
    /// <summary>
    /// Model override, same contract as [<c>GenerateOntologyRequest::model</c>];
    /// <c>None</c> uses the deployment's configured copilot model.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>question</c> property.</summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AssistantRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
