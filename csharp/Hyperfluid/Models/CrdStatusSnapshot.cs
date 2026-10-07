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
/// Projection of a Hyperfluid CRD's <c>.status</c> subresource, suitable for
/// surfacing in list endpoints so the UI can render a live status badge
/// without having to call kube-apiserver itself.
/// </summary>
/// <remarks>
/// - For <c>TrinoSchema</c>: <c>phase</c> + <c>message</c> are populated; drift fields
///   stay empty.
/// - For <c>TrinoTable</c>: all four fields are meaningful — <c>missing_columns</c>
///   and <c>extra_columns</c> come from the reconciler's drift detection.
/// </remarks>
public sealed partial record CrdStatusSnapshot
{
    /// <summary>
    /// Columns present in Trino but not declared in the CRD spec. The
    /// reconciler never drops these automatically. Empty for schemas.
    /// </summary>
    [JsonPropertyName("extraColumns")]
    public IReadOnlyList<string>? ExtraColumns { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Columns declared in the CRD spec but absent from the actual Trino
    /// table (subject to opt-in migration). Empty for schemas.
    /// </summary>
    [JsonPropertyName("missingColumns")]
    public IReadOnlyList<string>? MissingColumns { get; init; }

    /// <summary>
    /// <c>Pending</c> / <c>Ready</c> / <c>Drifted</c> / <c>Failed</c> / <c>Terminating</c>.
    /// Stringly-typed because <c>TrinoSchema</c> and <c>TrinoTable</c> don't share
    /// the same phase enum (Drifted is Table-only).
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CrdStatusSnapshot? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExtraColumns, other.ExtraColumns)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(MissingColumns, other.MissingColumns)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraColumns));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(MissingColumns));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
