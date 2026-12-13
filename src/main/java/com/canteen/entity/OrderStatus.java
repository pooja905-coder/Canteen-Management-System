package com.canteen.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public enum OrderStatus { PLACED, PREPARING, READY, COMPLETED, CANCELLED }
