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
/// What the caller must do next to hold a usable preview capability.
/// </summary>
public sealed partial record AuthorizePreviewResponse
{
    /// <summary>
    /// <c>null</c> when previews live one label under the console host: the response
    /// already carries the capability cookie, scoped to the console host, and
    /// the browser sends it to the preview subdomain on its own.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Non-null when the platform pins previews to a parent of their own. The
    /// console origin cannot then set a cookie the preview host would receive,
    /// so the capability is handed over instead: load this URL once (a
    /// <c>fetch</c> is enough — nothing needs to be read from the response) and the
    /// preview host answers with a **host-only** cookie. It is
    /// protocol-relative (<c>//host/path</c>), because the console cannot see the
    /// browser-facing scheme through the proxy chain; resolve it against the
    /// document.
    /// </para>
    /// <para>
    /// Short-lived by design — spend it immediately.
    /// </para>
    /// </remarks>
    [JsonPropertyName("handoff_url")]
    public string? HandoffUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuthorizePreviewResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HandoffUrl, other.HandoffUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HandoffUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
