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
/// One reason a table is not healthy.
/// </summary>
public sealed partial record TableHealthFinding
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required TableHealthFindingKind Kind { get; init; }

    /// <summary>
    /// The measured value. Its unit depends on <c>kind</c>; see the variant docs.
    /// </summary>
    [JsonPropertyName("observed")]
    public required double Observed { get; init; }

    /// <summary>
    /// The maintenance operation that fixes it — <c>compact_files</c>,
    /// <c>expire_snapshots</c>.
    /// </summary>
    [JsonPropertyName("remedy")]
    public required string Remedy { get; init; }

    /// <summary>The <c>severity</c> property.</summary>
    [JsonPropertyName("severity")]
    public required TableHealthSeverity Severity { get; init; }

    /// <summary>
    /// The value <c>observed</c> had to cross for this finding to fire, on the same
    /// scale. Returned so the UI can say what the verdict was measured against
    /// instead of asking the reader to trust it.
    /// </summary>
    [JsonPropertyName("threshold")]
    public required double Threshold { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TableHealthFinding? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Observed, other.Observed)
        && global::Hyperfluid.Equality.Equal(Remedy, other.Remedy)
        && global::Hyperfluid.Equality.Equal(Severity, other.Severity)
        && global::Hyperfluid.Equality.Equal(Threshold, other.Threshold)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Observed));
        hash.Add(global::Hyperfluid.Equality.Hash(Remedy));
        hash.Add(global::Hyperfluid.Equality.Hash(Severity));
        hash.Add(global::Hyperfluid.Equality.Hash(Threshold));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
