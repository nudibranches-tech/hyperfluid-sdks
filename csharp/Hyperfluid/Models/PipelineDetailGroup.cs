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
/// One section of a pipeline's configuration — its connections, or one step.
/// </summary>
/// <remarks>
/// Grouped rather than flat because the flat form had to carry the structure in
/// every label ("Labelize · Api key"), repeating the step name down the panel
/// and leaving the reader to spot where one step ended and the next began.
/// </remarks>
public sealed partial record PipelineDetailGroup
{
    /// <summary>
    /// What the step does, where the spec says so.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>fields</c> property.</summary>
    [JsonPropertyName("fields")]
    public required IReadOnlyList<PipelineDetailField> Fields { get; init; }

    /// <summary>
    /// The executor step type this section describes, e.g.
    /// <c>hyperfluid.builtins.labelize</c>. Passed through rather than translated:
    /// naming and iconography for a step belong to the console, which owns the
    /// graph vocabulary the reader has just seen above. Absent for the
    /// connections section, and for a step whose spec omits its type.
    /// </summary>
    [JsonPropertyName("step_type")]
    public string? StepType { get; init; }

    /// <summary>
    /// The step's name, or the heading for the pipeline's connections.
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineDetailGroup? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Fields, other.Fields)
        && global::Hyperfluid.Equality.Equal(StepType, other.StepType)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Fields));
        hash.Add(global::Hyperfluid.Equality.Hash(StepType));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
