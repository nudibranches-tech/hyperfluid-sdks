// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DeletePreviewResponse</c> object.</summary>
public sealed partial record DeletePreviewResponse
{
    /// <summary>
    /// <c>true</c> when the table or schema is declared on the platform. If <c>false</c>, the delete goes
    /// straight to Trino and nothing else is removed with it.
    /// </summary>
    [JsonPropertyName("crd_present")]
    public required bool CrdPresent { get; init; }

    /// <summary>
    /// Resources that will also be affected. Empty for table deletes
    /// today; populated for schema deletes with child-table count.
    /// </summary>
    [JsonPropertyName("downstream")]
    public required IReadOnlyList<DeletePreviewDownstream> Downstream { get; init; }

    /// <summary>
    /// Fully-qualified name of the target (<c>catalog.schema</c> or
    /// <c>catalog.schema.table</c>).
    /// </summary>
    [JsonPropertyName("fqn")]
    public required string Fqn { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public CrdOwner? Owner { get; init; }

    /// <summary>
    /// Canonical unqualified name the user types in the confirm box.
    /// Emitted by the server (instead of letting the client <c>split(".")</c>
    /// the <c>fqn</c>) so identifiers with embedded dots — Trino allows
    /// <c>"schema.with.dots"</c> when quoted — don't round-trip to a garbled
    /// token the user can't physically type.
    /// </summary>
    [JsonPropertyName("short_name")]
    public required string ShortName { get; init; }

    /// <summary>
    /// Pre-rendered, user-facing warnings. The UI can render them
    /// directly; severity controls the color.
    /// </summary>
    [JsonPropertyName("warnings")]
    public required IReadOnlyList<DeleteWarning> Warnings { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DeletePreviewResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CrdPresent, other.CrdPresent)
        && global::Hyperfluid.Equality.Equal(Downstream, other.Downstream)
        && global::Hyperfluid.Equality.Equal(Fqn, other.Fqn)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(ShortName, other.ShortName)
        && global::Hyperfluid.Equality.Equal(Warnings, other.Warnings)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CrdPresent));
        hash.Add(global::Hyperfluid.Equality.Hash(Downstream));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqn));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(ShortName));
        hash.Add(global::Hyperfluid.Equality.Hash(Warnings));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
