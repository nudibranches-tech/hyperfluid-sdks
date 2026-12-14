// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Sortable columns of a virtual machine's guest user list. A closed
/// vocabulary: the repository maps each variant to a fixed <c>ORDER BY</c>
/// fragment, so caller input never reaches the SQL.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachineUserSort>))]
public readonly partial record struct VirtualMachineUserSort(string Value) : IStringEnum<VirtualMachineUserSort>
{
    /// <summary><c>username</c></summary>
    public static VirtualMachineUserSort Username { get; } = new("username");

    /// <summary><c>phase</c></summary>
    public static VirtualMachineUserSort Phase { get; } = new("phase");

    /// <summary><c>has_password</c></summary>
    public static VirtualMachineUserSort HasPassword { get; } = new("has_password");

    /// <summary><c>created_at</c></summary>
    public static VirtualMachineUserSort CreatedAt { get; } = new("created_at");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "username" or "phase" or "has_password" or "created_at";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>username</c></summary>
        public const string Username = "username";

        /// <summary><c>phase</c></summary>
        public const string Phase = "phase";

        /// <summary><c>has_password</c></summary>
        public const string HasPassword = "has_password";

        /// <summary><c>created_at</c></summary>
        public const string CreatedAt = "created_at";
    }

    static VirtualMachineUserSort IStringEnum<VirtualMachineUserSort>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachineUserSort(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
