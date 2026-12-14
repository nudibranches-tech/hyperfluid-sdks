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
/// A drafted Spec, before anything is written. With <c>product_id</c>, it is compared with what that
/// product's Production runs and exposes the parts that product's <c>main</c> exposes; without, it
/// is a first version on the default template, exposing that template's <c>web</c> parts.
/// </summary>
public sealed partial record EvaluateRulesRequestDraftVariant
{
    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public string From { get; init; } = "draft";

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public Guid? ProductId { get; init; }

    /// <summary>
    /// The resources the version needs beside those its <c>spec.versions</c> say they need.
    /// </summary>
    [JsonPropertyName("resources")]
    public IReadOnlyList<Resource>? Resources { get; init; }

    /// <summary>The <c>spec</c> property.</summary>
    [JsonPropertyName("spec")]
    public required DraftSpec Spec { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EvaluateRulesRequestDraftVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Spec, other.Spec)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Spec));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
