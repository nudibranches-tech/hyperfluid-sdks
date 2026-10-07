// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who is requesting a trial (public signup form). Stored as the matching
/// lowercase/snake_case string in <c>signup_requests.requester_kind</c> (see the
/// table's CHECK constraint) — <c>as_str</c>/<c>parse_str</c> are the single source of
/// truth for that mapping.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequesterKind>))]
public readonly partial record struct RequesterKind(string Value) : IStringEnum<RequesterKind>
{
    /// <summary><c>personal</c></summary>
    public static RequesterKind Personal { get; } = new("personal");

    /// <summary><c>company</c></summary>
    public static RequesterKind Company { get; } = new("company");

    /// <summary><c>public_institution</c></summary>
    public static RequesterKind PublicInstitution { get; } = new("public_institution");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "personal" or "company" or "public_institution";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>personal</c></summary>
        public const string Personal = "personal";

        /// <summary><c>company</c></summary>
        public const string Company = "company";

        /// <summary><c>public_institution</c></summary>
        public const string PublicInstitution = "public_institution";
    }

    static RequesterKind IStringEnum<RequesterKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequesterKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
