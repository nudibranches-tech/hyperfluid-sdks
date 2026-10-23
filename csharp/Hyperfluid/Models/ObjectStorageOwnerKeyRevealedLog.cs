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
/// Audit payload for a console-mediated reveal of a Ceph RGW tenant-owner
/// key. The actor is the enclosing request's <c>oauth_id</c>: the caller for an
/// externally-authenticated read, or a fixed system actor for the internal
/// router (see <c>handlers::secrets::read_secret_value</c>'s <c>SYSTEM_REVEAL_ACTOR</c>).
/// </summary>
/// <remarks>
/// Never carries the secret's value, key id or any other secret material —
/// only what identifies which entry was revealed and, when resolvable, which
/// harbor it belongs to.
/// </remarks>
public sealed partial record ObjectStorageOwnerKeyRevealedLog
{
    /// <summary>
    /// Parsed from the secret's <c>harbor-id=&lt;uuid&gt;</c> tag
    /// (<c>harbor_binding_reconciler.rs</c>'s <c>owner_secret_id_tag</c>). <c>None</c> when
    /// the tag is absent or unparsable — the reveal is still recorded, just
    /// without a harbor attribution, rather than silently skipped.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// Secret-Manager id of the revealed entry.
    /// </summary>
    [JsonPropertyName("secret_id")]
    public required Guid SecretId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectStorageOwnerKeyRevealedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(SecretId, other.SecretId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
