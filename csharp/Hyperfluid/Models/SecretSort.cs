// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of the secrets list. A closed vocabulary: the repository
/// maps each variant to a fixed <c>ORDER BY</c> fragment, so caller input never
/// reaches the SQL. No <c>sort</c> keeps the default order, by name.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SecretSort>))]
public readonly partial record struct SecretSort(string Value) : IStringEnum<SecretSort>
{
    /// <summary><c>name</c></summary>
    public static SecretSort Name { get; } = new("name");

    /// <summary><c>secret_type</c></summary>
    public static SecretSort SecretType { get; } = new("secret_type");

    /// <summary><c>created_by</c></summary>
    public static SecretSort CreatedBy { get; } = new("created_by");

    /// <summary><c>created_at</c></summary>
    public static SecretSort CreatedAt { get; } = new("created_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "name" or "secret_type" or "created_by" or "created_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>name</c></summary>
        public const string Name = "name";

        /// <summary><c>secret_type</c></summary>
        public const string SecretType = "secret_type";

        /// <summary><c>created_by</c></summary>
        public const string CreatedBy = "created_by";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";
    }

    static SecretSort IStringEnum<SecretSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SecretSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
